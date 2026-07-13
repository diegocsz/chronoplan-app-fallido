/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.chronoplan.gestion;

import java.util.Collection;
import java.util.HashMap;
import java.util.TreeMap;

import org.springframework.stereotype.Service;

import com.chronoplan.modelo.Curso;
import com.chronoplan.modelo.Seccion;


/* -------------------------------------------------------------------------
 *  CLASE: GestorCursos
 *  Responsabilidad: administrar el catalogo (HashMap) y la vista ordenada
 *  (TreeMap). Punto unico de registro y consulta de datos.
 * ------------------------------------------------------------------------- */
@Service
public class GestorCursos {
    private HashMap<String, Curso> catalogo;             // acceso O(1) por codigo
    private TreeMap<String, Seccion> seccionesOrdenadas; // orden alfabetico O(log n)
 
    public GestorCursos() {
        this.catalogo = new HashMap<>();
        this.seccionesOrdenadas = new TreeMap<>();
    }
 
    public void registrarCurso(Curso c) {
        catalogo.put(c.getCodigo(), c);
        // Mantiene la vista ordenada de todas las secciones del catalogo
        for (Seccion s : c.obtenerSecciones()) {
            seccionesOrdenadas.put(s.getCodigo(), s);
        }
    }
 
    public Curso buscarCurso(String codigo) {
        return catalogo.get(codigo);     // O(1) promedio
    }
 
    public void eliminarCurso(String codigo) {
        Curso c = catalogo.remove(codigo);
        if (c != null) {
            for (Seccion s : c.obtenerSecciones()) {
                seccionesOrdenadas.remove(s.getCodigo());
            }
        }
    }
 
    // Validacion de duplicados (busqueda lineal, Paso 2 del flujo)
    public boolean existeSeccion(String codigoSeccion) {
        return seccionesOrdenadas.containsKey(codigoSeccion);
    }
 
    // Elimina una seccion concreta de su curso y de la vista ordenada
    public void eliminarSeccion(String codigoCurso, String codigoSeccion) {
        Curso c = catalogo.get(codigoCurso);
        if (c != null) {
            c.obtenerSecciones().removeIf(s -> s.getCodigo().equals(codigoSeccion));
        }
        seccionesOrdenadas.remove(codigoSeccion);
    }
 
    public Collection<Curso> listarCursos() {
        return catalogo.values();
    }
 
    public Collection<Seccion> listarSeccionesOrdenadas() {
        return seccionesOrdenadas.values();   // recorrido en orden alfabetico
    }
}