package com.german.poointerfaces.imprenta.model;

public class Pagina extends Hoja implements Imprimir{

    public Pagina(String contenido) {
        super(contenido);
    }

    @Override
    public String imprimir() {
        return this.contenido;
    }
}
