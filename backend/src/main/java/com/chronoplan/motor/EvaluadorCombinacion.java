
package com.chronoplan.motor;

import java.time.Duration;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.chronoplan.modelo.Combinacion;
import com.chronoplan.modelo.FranjaHoraria;
import com.chronoplan.modelo.Seccion;

public class EvaluadorCombinacion {

    /**
     * Suma de minutos libres entre clases consecutivas del mismo dia.
     * A mayor hueco total -> mayor penalizacion -> menor puntaje.
     */
    public static double calcularHuecos(Combinacion c) {
        // Agrupar franjas por dia
        Map<String, List<FranjaHoraria>> porDia = new HashMap<>();
        for (Seccion s : c.getSecciones()) {
            for (FranjaHoraria f : s.getFranjas()) {
                porDia.computeIfAbsent(f.getDia(), k -> new ArrayList<>()).add(f);
            }
        }

        long minutosHueco = 0;
        for (List<FranjaHoraria> lista : porDia.values()) {
            // ordenar por hora de inicio
            lista.sort(Comparator.comparing(FranjaHoraria::getHoraInicio));
            for (int i = 1; i < lista.size(); i++) {
                LocalTime finPrevia = lista.get(i - 1).getHoraFin();
                LocalTime inicioActual = lista.get(i).getHoraInicio();
                if (inicioActual.isAfter(finPrevia)) {
                    minutosHueco += Duration.between(finPrevia, inicioActual).toMinutes();
                }
            }
        }
        // Penalizacion: 1 punto por cada 30 min de espera acumulada
        return minutosHueco / 30.0;
    }

    /**
     * Premia que la carga este distribuida de forma uniforme entre los dias.
     * Se mide la dispersion (desviacion estandar) de minutos de clase por dia:
     * menos dispersion -> mas bonificacion (maximo 10 puntos).
     */
    public static double calcularEquilibrio(Combinacion c) {
        Map<String, Long> minutosPorDia = new HashMap<>();
        for (Seccion s : c.getSecciones()) {
            for (FranjaHoraria f : s.getFranjas()) {
                long dur = Duration.between(f.getHoraInicio(), f.getHoraFin()).toMinutes();
                minutosPorDia.merge(f.getDia(), dur, Long::sum);
            }
        }
        if (minutosPorDia.isEmpty()) return 0.0;

        double media = minutosPorDia.values().stream()
                .mapToLong(Long::longValue).average().orElse(0);
        double varianza = minutosPorDia.values().stream()
                .mapToDouble(m -> Math.pow(m - media, 2)).average().orElse(0);
        double desviacion = Math.sqrt(varianza);

        // Cuanto menor la desviacion, mayor la bonificacion (tope 10)
        double bonificacion = 10.0 - (desviacion / 30.0);
        return Math.max(0.0, bonificacion);
    }

    public static double puntajeTotal(Combinacion c) {
        double penalizacion = calcularHuecos(c);
        double equilibrio   = calcularEquilibrio(c);
        return (100.0 - penalizacion) + equilibrio;
    }
}