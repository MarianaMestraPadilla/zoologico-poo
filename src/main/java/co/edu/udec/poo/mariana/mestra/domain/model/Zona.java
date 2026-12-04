package co.edu.udec.poo.mariana.mestra.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Zona {
    private String id;
    private String nombre;
    private double extensionMetrosCuadrados;
    private List<Especie> especies;

    public Zona() {
        this.especies = new ArrayList<>();
    }

    public Zona(String id, String nombre, double extensionMetrosCuadrados) {
        this.id = id;
        this.nombre = nombre;
        this.extensionMetrosCuadrados = extensionMetrosCuadrados;
        this.especies = new ArrayList<>();
    }

    public void agregarEspecie(Especie especie) {
        if (especie != null && !this.especies.contains(especie)) {
            this.especies.add(especie);
        }
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getExtensionMetrosCuadrados() {
        return extensionMetrosCuadrados;
    }

    public void setExtensionMetrosCuadrados(double extensionMetrosCuadrados) {
        this.extensionMetrosCuadrados = extensionMetrosCuadrados;
    }

    public List<Especie> getEspecies() {
        return especies;
    }

    public void setEspecies(List<Especie> especies) {
        this.especies = especies;
    }

    @Override
    public String toString() {
        return "Zona{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", extensionMetrosCuadrados=" + extensionMetrosCuadrados +
                ", cantidadEspecies=" + (especies != null ? especies.size() : 0) +
                '}';
    }
}