package ui;

import data.GestorEntidades;
import model.GuiaTuristico;
import model.Vehiculo;
import model.ColaboradorExterno;

import javax.swing.JOptionPane;

public class MenuEntidades {

    private GestorEntidades gestor = new GestorEntidades();

    public MenuEntidades() {
        gestor.cargarEntidadesEjemplo();
    }

    public void iniciar() {

        boolean continuar = true;

        while (continuar) {

            String opcion = JOptionPane.showInputDialog(
                    "=== LLANQUIHUE TOUR ===\n\n" +
                            "1. Registrar guia turistico\n" +
                            "2. Registrar vehiculo\n" +
                            "3. Registrar colaborador externo\n" +
                            "4. Mostrar entidades\n" +
                            "5. Salir\n\n" +
                            "Seleccione una opcion:"
            );

            if (opcion == null) {
                break;
            }

            switch (opcion) {
                case "1":
                    registrarGuia();
                    break;

                case "2":
                    registrarVehiculo();
                    break;

                case "3":
                    registrarColaborador();
                    break;

                case "4":
                    JOptionPane.showMessageDialog(null, gestor.mostrarEntidades());
                    break;

                case "5":
                    continuar = false;
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opcion invalida");
            }
        }
    }

    private void registrarGuia() {

        String nombre = JOptionPane.showInputDialog("Ingrese el nombre del guia:");
        if (nombre == null) return;

        String rut = JOptionPane.showInputDialog("Ingrese el RUT:");
        if (rut == null) return;

        String especialidad = JOptionPane.showInputDialog("Ingrese la especialidad:");
        if (especialidad == null) return;

        String idioma = JOptionPane.showInputDialog("Ingrese el idioma:");
        if (idioma == null) return;

        if (nombre.isBlank() || rut.isBlank() || especialidad.isBlank() || idioma.isBlank()) {
            JOptionPane.showMessageDialog(null, "No puede dejar campos vacios.");
            return;
        }

        GuiaTuristico guia = new GuiaTuristico(nombre, rut, especialidad, idioma);

        gestor.agregarEntidad(guia);

        JOptionPane.showMessageDialog(null, "Guia turistico registrado correctamente.");
    }

    private void registrarVehiculo() {

        String patente = JOptionPane.showInputDialog("Ingrese la patente:");
        if (patente == null) return;

        String tipo = JOptionPane.showInputDialog("Ingrese el tipo de vehiculo:");
        if (tipo == null) return;

        String capacidadTexto = JOptionPane.showInputDialog("Ingrese la capacidad:");
        if (capacidadTexto == null) return;

        if (patente.isBlank() || tipo.isBlank() || capacidadTexto.isBlank()) {
            JOptionPane.showMessageDialog(null, "No puede dejar campos vacios.");
            return;
        }

        try {
            int capacidad = Integer.parseInt(capacidadTexto);

            if (capacidad <= 0) {
                JOptionPane.showMessageDialog(null, "La capacidad debe ser mayor a cero.");
                return;
            }

            Vehiculo vehiculo = new Vehiculo(patente, tipo, capacidad);

            gestor.agregarEntidad(vehiculo);

            JOptionPane.showMessageDialog(null, "Vehiculo registrado correctamente.");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "La capacidad debe ser un numero entero.");
        }
    }

    private void registrarColaborador() {

        String nombre = JOptionPane.showInputDialog("Ingrese el nombre del colaborador:");
        if (nombre == null) return;

        String rut = JOptionPane.showInputDialog("Ingrese el RUT:");
        if (rut == null) return;

        String empresa = JOptionPane.showInputDialog("Ingrese la empresa:");
        if (empresa == null) return;

        String servicio = JOptionPane.showInputDialog("Ingrese el servicio:");
        if (servicio == null) return;

        if (nombre.isBlank() || rut.isBlank() || empresa.isBlank() || servicio.isBlank()) {
            JOptionPane.showMessageDialog(null, "No puede dejar campos vacios.");
            return;
        }

        ColaboradorExterno colaborador = new ColaboradorExterno(nombre, rut, empresa, servicio);

        gestor.agregarEntidad(colaborador);

        JOptionPane.showMessageDialog(null, "Colaborador externo registrado correctamente.");
    }
}

