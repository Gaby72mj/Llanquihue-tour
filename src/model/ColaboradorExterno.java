package model;

public class ColaboradorExterno extends Persona implements Registrable {

    private String empresa;
    private String servicio;

    public ColaboradorExterno(String nombre, String rut, String empresa, String servicio) {
        super(nombre, rut, "Colaborador externo");
        this.empresa = empresa;
        this.servicio = servicio;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    public String getServicio() {
        return servicio;
    }

    public void setServicio(String servicio) {
        this.servicio = servicio;
    }

    @Override
    public String mostrarResumen() {
        return "Colaborador externo: " + getNombre() +
                ", RUT: " + getRut() +
                ", Empresa: " + empresa +
                ", Servicio: " + servicio;
    }
}
