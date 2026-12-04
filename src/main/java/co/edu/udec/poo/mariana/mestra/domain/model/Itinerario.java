package co.edu.udec.poo.mariana.mestra.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Itinerario {
    private String id;
    private String codigo;
    private double duracionHoras;
    private double longitudKm;
    private int capacidadMaximaVisitantes;
    private int numeroEspeciesVisitadas;
    private List<Zona> zonas;

    public Itinerario() {
        this.zonas = new ArrayList<>();
    }

    public Itinerario(String id, String codigo, double duracionHoras, double longitudKm,
                      int capacidadMaximaVisitantes, int numeroEspeciesVisitadas) {
        this.id = id;
        this.codigo = codigo;
        this.duracionHoras = duracionHoras;
        this.longitudKm = longitudKm;
        this.capacidadMaximaVisitantes = capacidadMaximaVisitantes;
        this.numeroEspeciesVisitadas = numeroEspeciesVisitadas;
        this.zonas = new ArrayList<>();
    }

    public void agregarZona(Zona zona) {
        if (zona != null && !this.zonas.contains(zona)) {
            this.zonas.add(zona);
        }
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public double getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(double duracionHoras) {
        this.duracionHoras = duracionHoras;
    }

    public double getLongitudKm() {
        return longitudKm;
    }

    public void setLongitudKm(double longitudKm) {
        this.longitudKm = longitudKm;
    }

    public int getCapacidadMaximaVisitantes() {
        return capacidadMaximaVisitantes;
    }

    public void setCapacidadMaximaVisitantes(int capacidadMaximaVisitantes) {
        this.capacidadMaximaVisitantes = capacidadMaximaVisitantes;
    }

    public int getNumeroEspeciesVisitadas() {
        return numeroEspeciesVisitadas;
    }

    public void setNumeroEspeciesVisitadas(int numeroEspeciesVisitadas) {
        this.numeroEspeciesVisitadas = numeroEspeciesVisitadas;
    }

    public List<Zona> getZonas() {
        return zonas;
    }

    public void setZonas(List<Zona> zonas) {
        this.zonas = zonas;
    }

    @Override
    public String toString() {
        return "Itinerario{" +
                "id='" + id + '\'' +
                ", codigo='" + codigo + '\'' +
                ", duracionHoras=" + duracionHoras +
                ", longitudKm=" + longitudKm +
                ", capacidadMaximaVisitantes=" + capacidadMaximaVisitantes +
                ", numeroEspeciesVisitadas=" + numeroEspeciesVisitadas +
                ", zonas=" + (zonas != null ? zonas.size() : 0) +
                '}';
    }
}