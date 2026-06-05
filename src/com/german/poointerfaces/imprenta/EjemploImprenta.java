package com.german.poointerfaces.imprenta;

import com.german.poointerfaces.imprenta.model.*;
import static com.german.poointerfaces.imprenta.model.Genero.*;

public class EjemploImprenta {

    public static void main(String[] args) {

        Curriculum cv = new Curriculum("Ing.en sistemas con 2 años de experiencia en proyectos web y movil","Carlos Germán", "Ingeniero en Sistemas");
        cv.addExperiencia("Mesero en Restaurante Tao Pai")
                .addExperiencia("Desarrollador web en Sitio Escolar")
                .addExperiencia("Desarrollador movil para App Escolar")
                .addExperiencia("Analista de Base de Datos");

        Libro libro = new Libro("Pepe Cuenca", "1000 formas de perder con mate", LOGICA);
        libro.addPagina(new Pagina("El mate del pastor es la jugada clasica de los principiantes"))
                .addPagina(new Pagina("Primero se juega peon e4 seguido por las negras peon e5, siguiente movimiento es"))
                .addPagina(new Pagina("Dama f3, respuesta de negras normalmente es desarrollar caballo b6"));

        Informe informe = new Informe("Avances del proyecto num 1", "ing.Carlos Germán", "dr.paulo palacios");

        imprimir(cv);
        System.out.println();
        imprimir(informe);
        System.out.println();
        imprimir(libro);
    }

    public static void imprimir(Imprimir imprimible){
        System.out.println(imprimible.imprimir());
    }
}
