package com.chronoplan.gestion;

import com.chronoplan.modelo.Curso;
import com.chronoplan.modelo.Seccion;
import com.chronoplan.modelo.FranjaHoraria;
import java.time.LocalTime;
import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;

@Component
public class DataInitializer {
    
    private final GestorCursos gestor;

    public DataInitializer(GestorCursos gestor) {
        this.gestor = gestor;
    }

    @PostConstruct
    public void init() {
        // =====================================================================
        // 1. 100000N21I - Administración y organización de empresas
        // =====================================================================
        Curso admEmpresas = new Curso("100000N21I", "Administración y organización de empresas");
        
        Seccion s40460 = new Seccion("40460", "Por Asignar");
        s40460.agregarFranja(new FranjaHoraria("Viernes", LocalTime.of(13, 30), LocalTime.of(15, 45)));
        
        Seccion s51024 = new Seccion("51024", "Chavez Atarama, Dennise Ivonne");
        s51024.agregarFranja(new FranjaHoraria("Viernes", LocalTime.of(11, 0), LocalTime.of(13, 15)));
        
        Seccion s40480 = new Seccion("40480", "Chavez Atarama, Dennise Ivonne");
        s40480.agregarFranja(new FranjaHoraria("Martes", LocalTime.of(16, 0), LocalTime.of(18, 15)));
        
        Seccion s40477 = new Seccion("40477", "Chavez Atarama, Dennise Ivonne");
        s40477.agregarFranja(new FranjaHoraria("Lunes", LocalTime.of(16, 0), LocalTime.of(18, 15)));
        
        Seccion s40491 = new Seccion("40491", "Galvez Dioses, Carlos Alberto");
        s40491.agregarFranja(new FranjaHoraria("Martes", LocalTime.of(20, 15), LocalTime.of(22, 30)));
        
        Seccion s40474 = new Seccion("40474", "Gonzales Alcedo, Richard Edgar");
        s40474.agregarFranja(new FranjaHoraria("Lunes", LocalTime.of(13, 30), LocalTime.of(15, 45)));
        
        Seccion s40446 = new Seccion("40446", "Gonzales Alcedo, Richard Edgar");
        s40446.agregarFranja(new FranjaHoraria("Viernes", LocalTime.of(8, 30), LocalTime.of(10, 45)));
        
        Seccion s40485 = new Seccion("40485", "Ladines Zapata, Indira Cristina");
        s40485.agregarFranja(new FranjaHoraria("Viernes", LocalTime.of(16, 0), LocalTime.of(18, 15)));
        
        Seccion s40483 = new Seccion("40483", "Vilchez Juarez, Henry Edison");
        s40483.agregarFranja(new FranjaHoraria("Miércoles", LocalTime.of(16, 0), LocalTime.of(18, 15)));
        
        admEmpresas.agregarSeccion(s40460); admEmpresas.agregarSeccion(s51024); admEmpresas.agregarSeccion(s40480);
        admEmpresas.agregarSeccion(s40477); admEmpresas.agregarSeccion(s40491); admEmpresas.agregarSeccion(s40474);
        admEmpresas.agregarSeccion(s40446); admEmpresas.agregarSeccion(s40485); admEmpresas.agregarSeccion(s40483);
        gestor.registrarCurso(admEmpresas);

        // =====================================================================
        // 2. 100000I58N - Curso integrador I: sistemas - software
        // =====================================================================
        Curso integradorSistemas = new Curso("100000I58N", "Curso integrador I: sistemas - software");
        
        Seccion s40501 = new Seccion("40501", "Asencios Vilchez, Richard Doann");
        s40501.agregarFranja(new FranjaHoraria("Martes", LocalTime.of(18, 30), LocalTime.of(20, 0)));
        s40501.agregarFranja(new FranjaHoraria("Jueves", LocalTime.of(18, 30), LocalTime.of(20, 0)));
        
        Seccion s40493 = new Seccion("40493", "Donayre Monteza, Francisco Alonso");
        s40493.agregarFranja(new FranjaHoraria("Miércoles", LocalTime.of(18, 30), LocalTime.of(20, 0)));
        s40493.agregarFranja(new FranjaHoraria("Viernes", LocalTime.of(18, 30), LocalTime.of(20, 0)));
        
        Seccion s40454 = new Seccion("40454", "More Valencia, Ruben Alexander");
        s40454.agregarFranja(new FranjaHoraria("Martes", LocalTime.of(10, 15), LocalTime.of(11, 45)));
        s40454.agregarFranja(new FranjaHoraria("Jueves", LocalTime.of(10, 15), LocalTime.of(11, 45)));
        
        Seccion s40468 = new Seccion("40468", "Tavara Ramos, Anthony Paul");
        s40468.agregarFranja(new FranjaHoraria("Martes", LocalTime.of(12, 0), LocalTime.of(13, 30)));
        s40468.agregarFranja(new FranjaHoraria("Jueves", LocalTime.of(12, 0), LocalTime.of(13, 30)));
        
        Seccion s40506 = new Seccion("40506", "Zapata Mantilla, Luis Andres Junior");
        s40506.agregarFranja(new FranjaHoraria("Martes", LocalTime.of(20, 15), LocalTime.of(21, 45)));
        s40506.agregarFranja(new FranjaHoraria("Jueves", LocalTime.of(20, 15), LocalTime.of(21, 45)));
        
        integradorSistemas.agregarSeccion(s40501); integradorSistemas.agregarSeccion(s40493);
        integradorSistemas.agregarSeccion(s40454); integradorSistemas.agregarSeccion(s40468);
        integradorSistemas.agregarSeccion(s40506);
        gestor.registrarCurso(integradorSistemas);

        // =====================================================================
        // 3. 100000SI58 - Hojas de estilo en cascada avanzado
        // =====================================================================
        Curso cssAvanzado = new Curso("100000SI58", "Hojas de estilo en cascada avanzado");
        
        Seccion s51025 = new Seccion("51025", "Garcia Vargas, Henry Miller");
        s51025.agregarFranja(new FranjaHoraria("Lunes", LocalTime.of(21, 0), LocalTime.of(22, 30)));
        
        Seccion s40489 = new Seccion("40489", "Rodriguez Rivera, Harold Lincoln");
        s40489.agregarFranja(new FranjaHoraria("Jueves", LocalTime.of(20, 15), LocalTime.of(21, 45)));
        
        Seccion s51022 = new Seccion("51022", "Rodriguez Rivera, Harold Lincoln");
        s51022.agregarFranja(new FranjaHoraria("Jueves", LocalTime.of(15, 30), LocalTime.of(17, 0)));
        
        Seccion s40465 = new Seccion("40465", "Tavara Ramos, Anthony Paul");
        s40465.agregarFranja(new FranjaHoraria("Miércoles", LocalTime.of(12, 0), LocalTime.of(13, 30)));
        
        Seccion s40452 = new Seccion("40452", "Tavara Ramos, Anthony Paul");
        s40452.agregarFranja(new FranjaHoraria("Miércoles", LocalTime.of(8, 30), LocalTime.of(10, 0)));
        
        cssAvanzado.agregarSeccion(s51025); cssAvanzado.agregarSeccion(s40489); cssAvanzado.agregarSeccion(s51022);
        cssAvanzado.agregarSeccion(s40465); cssAvanzado.agregarSeccion(s40452);
        gestor.registrarCurso(cssAvanzado);

        // =====================================================================
        // 4. 100000SI56 - Java script avanzado
        // =====================================================================
        Curso jsAvanzado = new Curso("100000SI56", "Java script avanzado");
        
        Seccion s40503 = new Seccion("40503", "Asencios Vilchez, Richard Doann");
        s40503.agregarFranja(new FranjaHoraria("Viernes", LocalTime.of(18, 30), LocalTime.of(20, 0)));
        s40503.agregarFranja(new FranjaHoraria("Sábado", LocalTime.of(18, 30), LocalTime.of(20, 0)));
        
        Seccion s40496 = new Seccion("40496", "Rodriguez Rivera, Harold Lincoln");
        s40496.agregarFranja(new FranjaHoraria("Lunes", LocalTime.of(18, 30), LocalTime.of(20, 0)));
        s40496.agregarFranja(new FranjaHoraria("Sábado", LocalTime.of(21, 0), LocalTime.of(22, 30)));
        
        Seccion s40471 = new Seccion("40471", "Tavara Ramos, Anthony Paul");
        s40471.agregarFranja(new FranjaHoraria("Martes", LocalTime.of(13, 45), LocalTime.of(15, 15)));
        s40471.agregarFranja(new FranjaHoraria("Miércoles", LocalTime.of(13, 45), LocalTime.of(15, 15)));
        
        Seccion s40457 = new Seccion("40457", "Tavara Ramos, Anthony Paul");
        s40457.agregarFranja(new FranjaHoraria("Lunes", LocalTime.of(10, 15), LocalTime.of(11, 45)));
        s40457.agregarFranja(new FranjaHoraria("Miércoles", LocalTime.of(10, 15), LocalTime.of(11, 45)));
        
        jsAvanzado.agregarSeccion(s40503); jsAvanzado.agregarSeccion(s40496);
        jsAvanzado.agregarSeccion(s40471); jsAvanzado.agregarSeccion(s40457);
        gestor.registrarCurso(jsAvanzado);

        // =====================================================================
        // 5. 100000SI57 - Marcos de desarrollo web
        // =====================================================================
        Curso marcosWeb = new Curso("100000SI57", "Marcos de desarrollo web");
        
        Seccion s40449 = new Seccion("40449", "Castillo Jimenez, Ivan Michell");
        s40449.agregarFranja(new FranjaHoraria("Lunes", LocalTime.of(12, 0), LocalTime.of(13, 30)));
        s40449.agregarFranja(new FranjaHoraria("Miércoles", LocalTime.of(12, 0), LocalTime.of(13, 30)));
        
        Seccion s40486 = new Seccion("40486", "Garcia Cordova, Edy Javier");
        s40486.agregarFranja(new FranjaHoraria("Lunes", LocalTime.of(20, 15), LocalTime.of(21, 45)));
        s40486.agregarFranja(new FranjaHoraria("Miércoles", LocalTime.of(20, 15), LocalTime.of(21, 45)));
        
        Seccion s40462 = new Seccion("40462", "Garcia Cordova, Edy Javier");
        s40462.agregarFranja(new FranjaHoraria("Martes", LocalTime.of(15, 30), LocalTime.of(17, 0)));
        s40462.agregarFranja(new FranjaHoraria("Miércoles", LocalTime.of(15, 30), LocalTime.of(17, 0)));
        
        Seccion s40498 = new Seccion("40498", "Garcia Vargas, Henry Miller");
        s40498.agregarFranja(new FranjaHoraria("Miércoles", LocalTime.of(18, 30), LocalTime.of(20, 0)));
        s40498.agregarFranja(new FranjaHoraria("Sábado", LocalTime.of(21, 0), LocalTime.of(22, 30)));
        
        marcosWeb.agregarSeccion(s40449); marcosWeb.agregarSeccion(s40486);
        marcosWeb.agregarSeccion(s40462); marcosWeb.agregarSeccion(s40498);
        gestor.registrarCurso(marcosWeb);
    }
}