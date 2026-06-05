package com.german.poointerfaces.imprenta.model;

abstract public class Hoja {

    protected String contenido;

    public Hoja(String contenido){
        this.contenido = contenido;
    }

    public abstract String imprimir();

}
