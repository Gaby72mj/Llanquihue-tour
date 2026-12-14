package data;

import model.Registrable;
import model.GuiaTuristico;
import model.Vehiculo;
import model.ColaboradorExterno;
import java.util.ArrayList;

public class GestorEntidades {

    private ArrayList<Registrable> entidades = new ArrayList<>();

    public void agregarEntidad(Registrable entidad) {
        entidades.add(entidad);
    }

    public void cargarEntidadesEjemplo() {
        agregarEntidad(new GuiaTuristico("Carmilla", "45322458-8", "Excursiones", "Español"));
        agregarEntidad(new Vehiculo("ANKM17", "Minibus", 19));
        agregarEntidad(new ColaboradorExterno("Hadrian", "98769832-5", "Turismo Sur", "Transporte"));
    }

    public String mostrarEntidades() {
        StringBuilder resumen = new StringBuilder();

        for (Registrable entidad : entidades) {

            if (entidad instanceof GuiaTuristico) {
                resumen.append("[GUIA TURISTICO]\n");

            } else if (entidad instanceof Vehiculo) {
                resumen.append("[VEHICULO]\n");

            } else if (entidad instanceof ColaboradorExterno) {
                resumen.append("[COLABORADOR EXTERNO]\n");
            }

            resumen.append(entidad.mostrarResumen()).append("\n\n");
        }

        return resumen.toString();
    }
}
