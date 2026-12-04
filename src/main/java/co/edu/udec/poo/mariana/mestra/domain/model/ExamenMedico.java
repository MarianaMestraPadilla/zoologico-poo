package co.edu.udec.poo.mariana.mestra.domain.model;

import java.time.LocalDate;

public abstract class ExamenMedico {
    private String id;
    private LocalDate fechaRealizacion;
    private String resultados;
    private String tratamientoAdministrado;
    private HistorialMedico historialMedico;

    public ExamenMedico() {
    }

    public ExamenMedico(String id, LocalDate fechaRealizacion, String resultados,
                        String tratamientoAdministrado, HistorialMedico historialMedico) {
        this.id = id;
        this.fechaRealizacion = fechaRealizacion;
        this.resultados = resultados;
        this.tratamientoAdministrado = tratamientoAdministrado;
        this.historialMedico = historialMedico;
        if (historialMedico != null) {
            historialMedico.registrarExamen(this);
        }
    }

    public abstract String getTipoExamen();

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public LocalDate getFechaRealizacion() {
        return fechaRealizacion;
    }

    public void setFechaRealizacion(LocalDate fechaRealizacion) {
        this.fechaRealizacion = fechaRealizacion;
    }

    public String getResultados() {
        return resultados;
    }

    public void setResultados(String resultados) {
        this.resultados = resultados;
    }

    public String getTratamientoAdministrado() {
        return tratamientoAdministrado;
    }

    public void setTratamientoAdministrado(String tratamientoAdministrado) {
        this.tratamientoAdministrado = tratamientoAdministrado;
    }

    public HistorialMedico getHistorialMedico() {
        return historialMedico;
    }

    public void setHistorialMedico(HistorialMedico historialMedico) {
        this.historialMedico = historialMedico;
        if (historialMedico != null) {
            historialMedico.registrarExamen(this);
        }
    }

    @Override
    public String toString() {
        return getTipoExamen() + "{" +
                "id='" + id + '\'' +
                ", fechaRealizacion=" + fechaRealizacion +
                ", resultados='" + resultados + '\'' +
                ", tratamientoAdministrado='" + tratamientoAdministrado + '\'' +
                '}';
    }
}