package service;

import java.io.*;
import java.util.*;

public class ArchivoService {

    public void guardar(
            List<String> datos,
            String archivo) {

        try (BufferedWriter bw =
                     new BufferedWriter(
                             new FileWriter(
                                     archivo))) {

            for (String dato : datos) {

                bw.write(dato);
                bw.newLine();
            }

        } catch (IOException e) {

            System.out.println(
                    e.getMessage());
        }
    }

    public List<String> leer(
            String archivo) {

        List<String> datos =
                new ArrayList<>();

        try (BufferedReader br =
                     new BufferedReader(
                             new FileReader(
                                     archivo))) {

            String linea;

            while ((linea = br.readLine())
                    != null) {

                datos.add(linea);
            }

        } catch (IOException e) {

            System.out.println(
                    e.getMessage());
        }

        return datos;
    }
}