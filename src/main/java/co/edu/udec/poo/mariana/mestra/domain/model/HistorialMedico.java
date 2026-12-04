package co.edu.udec.poo.mariana.mestra.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class HistorialMedico {
    private String id;
    private Especie especie;
    private LocalDate fechaApertura;
    private String condicionesPreexistentes;
    private String riesgosPotenciales;
    private List<ExamenMedico> examenes;

    public HistorialMedico() {
        this.examenes = new ArrayList<>();
    }

    public HistorialMedico(String id, Especie especie, LocalDate fechaApertura,
                           String condicionesPreexistentes, String riesgosPotenciales) {
        this.id = id;
        this.especie = especie;
        this.fechaApertura = fechaApertura;
        this.condicionesPreexistentes = condicionesPreexistentes;
        this.riesgosPotenciales = riesgosPotenciales;
        this.examenes = new ArrayList<>();
        if (especie != null) {
            especie.setHistorialMedico(this);
        }
    }

    public void registrarExamen(ExamenMedico examen) {
        if (examen != null && !this.examenes.contains(examen)) {
            this.examenes.add(examen);
        }
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Especie getEspecie() {
        return especie;
    }

    public void setEspecie(Especie especie) {
        this.especie = especie;
        if (especie != null) {
            especie.setHistorialMedico(this);
        }
    }

    public LocalDate getFechaApertura() {
        return fechaApertura;
    }

    public void setFechaApertura(LocalDate fechaApertura) {
        this.fechaApertura = fechaApertura;
    }

    public String getCondicionesPreexistentes() {
        return condicionesPreexistentes;
    }

    public void setCondicionesPreexistentes(String condicionesPreexistentes) {
        this.condicionesPreexistentes = condicionesPreexistentes;
    }

    public String getRiesgosPotenciales() {
        return riesgosPotenciales;
    }

    public void setRiesgosPotenciales(String riesgosPotenciales) {
        this.riesgosPotenciales = riesgosPotenciales;
    }

    public List<ExamenMedico> getExamenes() {
        return examenes;
    }

    public void setExamenes(List<ExamenMedico> examenes) {
        this.examenes = examenes;
    }

    @Override
    public String toString() {
        return "HistorialMedico{" +
                "id='" + id + '\'' +
                ", especie=" + (especie != null ? especie.getNombreEspanol() : "Sin especie") +
                ", fechaApertura=" + fechaApertura +
                ", condicionesPreexistentes='" + condicionesPreexistentes + '\'' +
                ", riesgosPotenciales='" + riesgosPotenciales + '\'' +
                ", cantidadExamenes=" + (examenes != null ? examenes.size() : 0) +
                '}';
    }
}