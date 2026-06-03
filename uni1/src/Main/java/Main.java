package Main.java;

import controller.ContenidoController;
import uni1.Documental;
import uni1.Pelicula;
import uni1.SerieTV;

public class Main {

    public static void main(
            String[] args) {

        ContenidoController controller =
                new ContenidoController();

        controller.agregarContenido(
                new Pelicula(
                        "Avatar",
                        2009,
                        "James Cameron"));

        controller.agregarContenido(
                new SerieTV(
                        "Dark",
                        2017,
                        3));

        controller.agregarContenido(
                new Documental(
                        "Cosmos",
                        1980,
                        "Ciencia"));

        controller.mostrarContenidos();
    }
}