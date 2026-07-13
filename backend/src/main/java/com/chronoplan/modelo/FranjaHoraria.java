/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.chronoplan.modelo;

import java.time.LocalTime;

/* -------------------------------------------------------------------------
 *  CLASE: FranjaHoraria  (nivel hoja - unidad minima de datos)
 *  Responsabilidad: representar un bloque de clase y detectar solapamientos.
 * ------------------------------------------------------------------------- */
public class FranjaHoraria {

    private String dia;            // "lunes", "martes", ...
    private LocalTime horaInicio;
    private LocalTime horaFin;

    public FranjaHoraria(String dia, LocalTime horaInicio, LocalTime horaFin) {
        this.dia = dia.toLowerCase();
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
    }

    /**
     * Dos franjas se superponen si y solo si se cumplen SIMULTANEAMENTE las
     * tres condiciones (Tabla 10 del documento): 1) mismo dia 2)
     * this.horaInicio  <  otra.horaFin
     *   3) this.horaFin > otra.horaInicio
     */
    public boolean conflictaCon(FranjaHoraria otra) {
        return this.dia.equals(otra.dia)
                && this.horaInicio.isBefore(otra.horaFin)
                && this.horaFin.isAfter(otra.horaInicio);
    }

    public String getDia() {
        return dia;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public LocalTime getHoraFin() {
        return horaFin;
    }

    @Override
    public String toString() {
        return dia + " " + horaInicio + "-" + horaFin;
    }
}
