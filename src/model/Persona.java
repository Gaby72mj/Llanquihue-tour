package model;

public class Persona {

    private String nombre;
    private String rut;
    private String rol;

    public Persona(String nombre, String rut, String rol) {
        this.nombre = nombre;
        this.rut = rut;
        this.rol = rol;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    @Override
    public String toString() {
        return "Persona{" +
                "nombre='" + nombre + '\'' +
                ", rut='" + rut + '\'' +
                ", rol='" + rol + '\'' +
                '}';

    }
}

