package co.edu.udec.poo.mariana.mestra.domain.model;

import java.time.LocalDate;

public class AsignacionCuidador {
    private String id;
    private Cuidador cuidador;
    private Especie especie;
    private LocalDate fechaAsumeResponsabilidad;

    public AsignacionCuidador() {
    }

    public AsignacionCuidador(String id, Cuidador cuidador, Especie especie,
                              LocalDate fechaAsumeResponsabilidad) {
        this.id = id;
        this.cuidador = cuidador;
        this.especie = especie;
        this.fechaAsumeResponsabilidad = fechaAsumeResponsabilidad;
        if (cuidador != null) {
            cuidador.agregarAsignacion(this);
        }
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Cuidador getCuidador() {
        return cuidador;
    }

    public void setCuidador(Cuidador cuidador) {
        this.cuidador = cuidador;
        if (cuidador != null) {
            cuidador.agregarAsignacion(this);
        }
    }

    public Especie getEspecie() {
        return especie;
    }

    public void setEspecie(Especie especie) {
        this.especie = especie;
    }

    public LocalDate getFechaAsumeResponsabilidad() {
        return fechaAsumeResponsabilidad;
    }

    public void setFechaAsumeResponsabilidad(LocalDate fechaAsumeResponsabilidad) {
        this.fechaAsumeResponsabilidad = fechaAsumeResponsabilidad;
    }

    @Override
    public String toString() {
        return "AsignacionCuidador{" +
                "id='" + id + '\'' +
                ", cuidador=" + (cuidador != null ? cuidador.getNombre() : "Sin cuidador") +
                ", especie=" + (especie != null ? especie.getNombreEspanol() : "Sin especie") +
                ", fechaAsumeResponsabilidad=" + fechaAsumeResponsabilidad +
                '}';
    }
}