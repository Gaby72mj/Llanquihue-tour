package data;

import model.RutaGastronomica;
import model.PaseoLacustre;
import model.ExcursionCultural;
import model.ServicioTuristico;

import java.util.List;
import java.util.ArrayList;

public class GestorServicios {

    public static List<ServicioTuristico> crearServicios() {

        RutaGastronomica ruta1 = new RutaGastronomica("Sabores del Sur", 4, 5);
        RutaGastronomica ruta2 = new RutaGastronomica("Ruta Chilota", 6, 7);

        PaseoLacustre paseo1 = new PaseoLacustre("Lago Llanquihue", 3, "Catamaran");
        PaseoLacustre paseo2 = new PaseoLacustre("Lago Todos los Santos", 2, "Lancha");

        ExcursionCultural excursion1 = new ExcursionCultural("Historia de Frutillar", 3, "Museo Colonial Aleman");
        ExcursionCultural excursion2 = new ExcursionCultural("Patrimonio de Chiloe", 5, "Iglesias de Chiloe");

        List<ServicioTuristico> servicios = new ArrayList<>();
        servicios.add(ruta1);
        servicios.add(ruta2);
        servicios.add(paseo1);
        servicios.add(paseo2);
        servicios.add(excursion1);
        servicios.add(excursion2);

        return servicios;
    }

}

