package co.edu.udec.poo.mariana.mestra.domain.model;

import java.time.LocalDateTime;

public class ProgramacionExamen {
    private String id;
    private LocalDateTime fechaCita;
    private String frecuencia;
    private String personalRecursos;
    private Especie especie;
    private ExamenMedico examen;

    public ProgramacionExamen() {
    }

    public ProgramacionExamen(String id, LocalDateTime fechaCita, String frecuencia,
                              String personalRecursos, Especie especie, ExamenMedico examen) {
        this.id = id;
        this.fechaCita = fechaCita;
        this.frecuencia = frecuencia;
        this.personalRecursos = personalRecursos;
        this.especie = especie;
        this.examen = examen;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public LocalDateTime getFechaCita() {
        return fechaCita;
    }

    public void setFechaCita(LocalDateTime fechaCita) {
        this.fechaCita = fechaCita;
    }

    public String getFrecuencia() {
        return frecuencia;
    }

    public void setFrecuencia(String frecuencia) {
        this.frecuencia = frecuencia;
    }

    public String getPersonalRecursos() {
        return personalRecursos;
    }

    public void setPersonalRecursos(String personalRecursos) {
        this.personalRecursos = personalRecursos;
    }

    public Especie getEspecie() {
        return especie;
    }

    public void setEspecie(Especie especie) {
        this.especie = especie;
    }

    public ExamenMedico getExamen() {
        return examen;
    }

    public void setExamen(ExamenMedico examen) {
        this.examen = examen;
    }

    @Override
    public String toString() {
        return "ProgramacionExamen{" +
                "id='" + id + '\'' +
                ", fechaCita=" + fechaCita +
                ", frecuencia='" + frecuencia + '\'' +
                ", personalRecursos='" + personalRecursos + '\'' +
                ", especie=" + (especie != null ? especie.getNombreEspanol() : "Sin especie") +
                ", examen=" + (examen != null ? examen.getId() : "Sin examen") +
                '}';
    }
}