/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.chronoplan.motor;

import com.chronoplan.gestion.GestorCursos;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Stack;
import com.chronoplan.modelo.Combinacion;
import com.chronoplan.modelo.Curso;
import com.chronoplan.modelo.FranjaHoraria;
import com.chronoplan.modelo.Seccion;

/* -------------------------------------------------------------------------
 *  CLASE: MotorBacktracking
 *  Responsabilidad: nucleo del sistema. Explora combinaciones con
 *  recursion + Stack, poda por conflicto y construye el ranking (PriorityQueue).
 * ------------------------------------------------------------------------- */
public class MotorBacktracking {
    private Stack<Seccion> pila;                       // estado actual
    private PriorityQueue<Combinacion> combinaciones;  // ranking (heap)
    private GestorCursos gestor;

    public MotorBacktracking(GestorCursos gestor) {
        this.gestor = gestor;
        this.pila = new Stack<>();
        this.combinaciones = new PriorityQueue<>();
    }

    public PriorityQueue<Combinacion> generarCombinaciones() {
        pila.clear();
        combinaciones.clear();
        List<Curso> listaCursos = new ArrayList<>(gestor.listarCursos());
        explorar(listaCursos, 0);
        return combinaciones;
    }

    // Recursion clasica de backtracking
    private void explorar(List<Curso> cursos, int indice) {
        if (indice == cursos.size()) {
            // Combinacion completa: evaluar y guardar
            Combinacion comb = new Combinacion(pila);
            comb.calcularPuntaje();
            combinaciones.add(comb);          // insercion O(log n)
            return;
        }

        Curso cursoActual = cursos.get(indice);
        for (Seccion seccion : cursoActual.obtenerSecciones()) {
            if (!detectarConflicto(seccion)) {
                pila.push(seccion);                 // elegir  - O(1)
                explorar(cursos, indice + 1);       // recursion
                pila.pop();                         // deshacer - O(1)
            }
            // Si hay conflicto: poda temprana (no se explora esa rama)
        }
    }

    /**
     * Compara la seccion candidata contra TODAS las secciones ya elegidas
     * en la pila. Devuelve true en cuanto encuentra un solapamiento.
     */
    public boolean detectarConflicto(Seccion seccionNueva) {
        for (Seccion seccionElegida : pila) {
            for (FranjaHoraria a : seccionNueva.getFranjas()) {
                for (FranjaHoraria b : seccionElegida.getFranjas()) {
                    if (a.conflictaCon(b)) {
                        return true;     // conflicto detectado
                    }
                }
            }
        }
        return false;                    // sin conflictos
    }
}