package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import controller.ContenidoController;
import uni1.Pelicula;

class ContenidoTest {

    @Test
    void agregarContenido() {

        ContenidoController controller =
                new ContenidoController();

        controller.agregarContenido(
                new Pelicula(
                        "Avatar",
                        2009,
                        "James Cameron"));

        assertEquals(
                1,
                controller.totalContenidos());
    }
}