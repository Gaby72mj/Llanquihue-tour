package model;

public class GuiaTuristico extends Persona implements Registrable {

    private String especialidad;
    private String idioma;

    public GuiaTuristico(String nombre, String rut, String especialidad, String idioma) {
        super(nombre, rut, "Guia turistico");
        this.especialidad = especialidad;
        this.idioma = idioma;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    @Override
    public String mostrarResumen() {
        return "Guia turistico: " + getNombre() +
                ", RUT: " + getRut() +
                ", Especialidad: " + especialidad +
                ", Idioma: " + idioma;
    }
}
