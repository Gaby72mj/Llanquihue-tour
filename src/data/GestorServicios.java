package data;

import model.RutaGastronomica;
import model.PaseoLacustre;
import model.ExcursionCultural;
import model.ServicioTuristico;

public class GestorServicios {

    public static ServicioTuristico[] crearServicios() {

        RutaGastronomica ruta1 = new RutaGastronomica("Sabores del Sur", 4, 5);
        RutaGastronomica ruta2 = new RutaGastronomica("Ruta Chilota", 6, 7);

        PaseoLacustre paseo1 = new PaseoLacustre("Lago Llanquihue", 3, "Catamaran");
        PaseoLacustre paseo2 = new PaseoLacustre("Lago Todos los Santos", 2, "Lancha");

        ExcursionCultural excursion1 = new ExcursionCultural("Historia de Frutillar", 3, "Museo Colonial Aleman");
        ExcursionCultural excursion2 = new ExcursionCultural("Patrimonio de Chiloe", 5, "Iglesias de Chiloe");

        return new ServicioTuristico[] {
                ruta1, ruta2,
                paseo1, paseo2,
                excursion1, excursion2
        };
    }

}
