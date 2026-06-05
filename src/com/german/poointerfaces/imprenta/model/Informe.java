package com.german.poointerfaces.imprenta.model;

public class Informe extends Hoja implements Imprimir{

    private String autor;
    private String revisor;

    public Informe(String contenido, String autor, String revisor) {
        super(contenido);
        this.autor = autor;
        this.revisor = revisor;
    }

    @Override
    public String imprimir() {
        return "Informe escrito por: " + this.autor
                + ", Revisado por: " + this.revisor
                + "\n" + this.contenido;
    }
}
