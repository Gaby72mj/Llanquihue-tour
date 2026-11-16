package data;

import model.Tour;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class GestorDatos {

    public static ArrayList<Tour> cargarTours() {
        ArrayList<Tour> tours = new ArrayList<>();

        try (BufferedReader lector = new BufferedReader(
                new FileReader("resources/tours.txt"))) {

            String linea;

            while ((linea = lector.readLine()) != null) {

                if (linea.trim().isEmpty()) {
                    continue;
                }

                String[] datos = linea.split(";");

                String nombre = datos[0];
                String tipo = datos[1];
                int precio = Integer.parseInt(datos[2]);

                Tour tour = new Tour(nombre, tipo, precio);
                tours.add(tour);

            }

        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }

        return tours;
    }
}
