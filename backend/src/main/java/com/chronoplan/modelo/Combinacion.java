/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.chronoplan.modelo;

import java.util.LinkedList;
import java.util.List;
import com.chronoplan.motor.EvaluadorCombinacion;


/* -------------------------------------------------------------------------
 *  CLASE: Combinacion
 *  Responsabilidad: representar un horario completo (una seccion por curso)
 *  con su puntaje. Es Comparable para que la PriorityQueue la ordene.
 * ------------------------------------------------------------------------- */
public class Combinacion implements Comparable<Combinacion> {
    private LinkedList<Seccion> secciones;
    private double puntaje;

    public Combinacion(List<Seccion> secciones) {
        // copia defensiva: la pila se modifica durante el backtracking
        this.secciones = new LinkedList<>(secciones);
        this.puntaje = 0.0;
    }

    public void calcularPuntaje() {
        this.puntaje = EvaluadorCombinacion.puntajeTotal(this);
    }

    public LinkedList<Seccion> getSecciones() { return secciones; }
    public double getPuntaje() { return puntaje; }

    // Mayor puntaje primero -> PriorityQueue como max-heap
    @Override
    public int compareTo(Combinacion otra) {
        return Double.compare(otra.puntaje, this.puntaje);
    }

    public boolean contieneDocente(String docente) {
        for (Seccion s : secciones) {
            if (s.getDocente().equalsIgnoreCase(docente)) return true;
        }
        return false;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Puntaje %.1f%n", puntaje));
        for (Seccion s : secciones) {
            sb.append("      - ").append(s).append("\n");
        }
        return sb.toString();
    }
}