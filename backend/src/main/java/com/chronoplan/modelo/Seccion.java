/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.chronoplan.modelo;

import java.util.LinkedList;

/* -------------------------------------------------------------------------
 *  CLASE: Seccion  (nivel intermedio)
 *  Responsabilidad: agrupar las franjas horarias de un docente.
 * ------------------------------------------------------------------------- */
public class Seccion {
    private String codigo;     // ej. "MAT101-A"
    private String docente;
    private LinkedList<FranjaHoraria> franjas;

    public Seccion(String codigo, String docente) {
        this.codigo = codigo;
        this.docente = docente;
        this.franjas = new LinkedList<>();
    }

    // Insercion en O(1) al final de la LinkedList
    public void agregarFranja(FranjaHoraria f) {
        franjas.add(f);
    }

    public LinkedList<FranjaHoraria> getFranjas() { return franjas; }
    public String getCodigo()  { return codigo; }
    public String getDocente() { return docente; }

    @Override
    public String toString() {
        return codigo + " (Prof. " + docente + ") " + franjas;
    }
}