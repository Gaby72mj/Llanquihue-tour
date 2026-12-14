package ui;

import data.GestorDatos;
import model.Tour;
import model.Persona;
import java.util.ArrayList;
import data.GestorServicios;
import model.ServicioTuristico;
import java.util.List;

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

        System.out.println("\n=== BUSQUEDA POR NOMBRE ===");

        String nombreBuscado = "Paseo Lago Llanquihue";

        for (Tour tour : tours) {
            if (tour.getNombre().equalsIgnoreCase(nombreBuscado)) {
                System.out.println("Tour encontrado: " + tour);
            }
        }

        ArrayList<Persona> personas = GestorDatos.cargaPersonas();

        System.out.println("\n=== PERSONAS REGISTRADAS ===");

        for (Persona persona : personas) {
            System.out.println(persona);
        }

        System.out.println("\n=== BUSQUEDA POR ROL ===");

        String rolBuscado = "Guia";

        for (Persona persona : personas) {
            if (persona.getRol().equalsIgnoreCase(rolBuscado)) {
                System.out.println("Persona encontrada: " + persona);
            }
        }

        List<ServicioTuristico> servicios = GestorServicios.crearServicios();

        System.out.println("\n=== SERVICIOS TURISTICOS ===");

        for (ServicioTuristico servicio : servicios) {
            servicio.mostrarInformacion();
            System.out.println("--------------------");
        }

        System.out.println("\n=== GESTION DE ENTIDADES ===");

        MenuEntidades menu = new MenuEntidades();
        menu.iniciar();
    }
}
