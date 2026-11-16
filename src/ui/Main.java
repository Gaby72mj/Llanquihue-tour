package ui;

import data.GestorDatos;
import model.Tour;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<Tour> tours = GestorDatos.cargarTours();

        System.out.println("=== TODOS LOS TOURS ===");

        for (Tour tour : tours) {
            System.out.println(tour);
        }

        System.out.println("\n=== TOURS GASTRONOMICOS ===");

        for (Tour tour : tours)  {
            if (tour.getTipo().equalsIgnoreCase("Gastronomico")) {
                System.out.println(tour);
            }
        }
    }
}
