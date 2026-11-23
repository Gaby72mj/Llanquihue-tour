package data;

import model.Tour;
import model.Persona;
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

                if (datos.length != 3) {
                    System.out.println("Registro incompleto: " + linea);
                    continue;
                }
                try {
                    String nombre = datos[0];
                    String tipo = datos[1];
                    int precio = Integer.parseInt(datos[2]);

                    Tour tour = new Tour(nombre, tipo, precio);
                    tours.add(tour);

                } catch (NumberFormatException e) {
                    System.out.println("Precio invalido: " + linea);

                } catch (IllegalArgumentException e) {
                    System.out.println("Datos invalidos: " + e.getMessage());
                }
            }

        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }

        return tours;
    }

    public static ArrayList<Persona> cargaPersonas() {
        ArrayList<Persona> personas = new ArrayList<>();

        try (BufferedReader lector = new BufferedReader(
                new FileReader("resources/personas.txt"))) {

            String linea;
            while((linea = lector.readLine()) != null) {

                if (linea.trim().isEmpty()) {
                    continue;
                }

                String[] datos = linea.split(";");

                if (datos.length != 3) {
                    System.out.println("Registro de persona incompleto: " + linea);
                    continue;
                }

                String nombre = datos[0];
                String rut = datos[1];
                String rol = datos[2];

                if (nombre.trim().isEmpty() ||
                rut.trim().isEmpty() ||
                rol.trim().isEmpty()) {

                    System.out.println("Datos de persona incompletos: " + linea);
                    continue;
                }
                boolean duplicado = false;

                for (Persona personaExistente : personas) {
                    if (personaExistente.getRut().equalsIgnoreCase(rut)) {
                        duplicado = true;
                        break;
                    }
                }

                if (!duplicado) {
                    Persona persona = new Persona(nombre, rut, rol);
                    personas.add(persona);
                } else {
                    System.out.println("RUT duplicado: " + rut);
                }
            }
        }catch (IOException e) {
            System.out.println("Error al leer personas: " + e.getMessage());
        }

        return personas;
    }
}
