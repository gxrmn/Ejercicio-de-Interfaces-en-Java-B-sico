package com.german.poointerfaces.imprenta.model;

import java.util.ArrayList;
import java.util.List;

public class Curriculum extends Hoja implements Imprimir{

    private String persona;
    private String carrera;
    private List<String> experiencias;

    public Curriculum(String contenido, String persona, String carrera) {
        super(contenido);
        this.persona = persona;
        this.carrera = carrera;
        this.experiencias = new ArrayList<>();
    }

    public Curriculum addExperiencia(String exp){
        experiencias.add(exp);
        return this;
    }

    @Override
    public String imprimir() {
        StringBuilder sb = new StringBuilder("Nombre: ");
        sb.append(persona).append("\n")
                .append("Resumen: ").append(this.contenido)
                .append("\n").append("Profesion: ").append(this.carrera)
                .append("\n").append("Experiencia: ").append("\n");
        for(String experiencia: this.experiencias){
            sb.append("- " + experiencia).append("\n");
        }
        return sb.toString();
    }
}
