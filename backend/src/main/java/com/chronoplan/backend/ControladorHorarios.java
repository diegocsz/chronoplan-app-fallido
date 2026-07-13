package com.chronoplan.backend;

import org.springframework.web.bind.annotation.*;
import com.chronoplan.gestion.GestorCursos;
import com.chronoplan.motor.MotorBacktracking;
import com.chronoplan.modelo.Combinacion;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ControladorHorarios {

    private final GestorCursos gestor;

    // Inyectamos el gestor que ya tiene los datos cargados por DataInitializer
    public ControladorHorarios(GestorCursos gestor) {
        this.gestor = gestor;
    }

    @GetMapping("/generar")
    public List<Combinacion> generarHorarios() {
        MotorBacktracking motor = new MotorBacktracking(gestor);
        PriorityQueue<Combinacion> pq = motor.generarCombinaciones();
        
        // Convertimos la PriorityQueue a una List para que sea fácil de enviar como JSON
        return new ArrayList<>(pq);
    }
}