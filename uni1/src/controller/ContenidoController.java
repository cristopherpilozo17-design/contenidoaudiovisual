package controller;

import java.util.*;

import uni1.ContenidoAudiovisual;

public class ContenidoController {

    private List<ContenidoAudiovisual>
            contenidos;

    public ContenidoController() {

        contenidos =
                new ArrayList<>();
    }

    public void agregarContenido(
            ContenidoAudiovisual contenido) {

        contenidos.add(contenido);
    }

    public void mostrarContenidos() {

        for (
                ContenidoAudiovisual c
                : contenidos
        ) {

            System.out.println(
                    c.mostrarInformacion());
        }
    }

    public int totalContenidos() {

        return contenidos.size();
    }
}