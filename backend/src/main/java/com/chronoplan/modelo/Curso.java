/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.chronoplan.modelo;

import java.util.LinkedList;

/* -------------------------------------------------------------------------
 *  CLASE: Curso  (nivel raiz del dominio)
 *  Responsabilidad: agrupar las secciones disponibles de un curso.
 * ------------------------------------------------------------------------- */
public class Curso {
    private String codigo;    // ej. "MAT101"
    private String nombre;
    private LinkedList<Seccion> secciones;

    public Curso(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.secciones = new LinkedList<>();
    }

    public void agregarSeccion(Seccion s) {
        secciones.add(s);                 // O(1)
    }

    public LinkedList<Seccion> obtenerSecciones() { return secciones; }
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " (" + secciones.size() + " secciones)";
    }
}
