package co.edu.udec.poo.mariana.mestra.domain.model;

import java.time.LocalDate;

public class EvaluacionDental extends ExamenMedico {
    private String estadoCavidadBucal;
    private String anomaliasDentales;

    public EvaluacionDental() {
        super();
    }

    public EvaluacionDental(String id, LocalDate fechaRealizacion, String resultados,
                            String tratamientoAdministrado, HistorialMedico historialMedico,
                            String estadoCavidadBucal, String anomaliasDentales) {
        super(id, fechaRealizacion, resultados, tratamientoAdministrado, historialMedico);
        this.estadoCavidadBucal = estadoCavidadBucal;
        this.anomaliasDentales = anomaliasDentales;
    }

    @Override
    public String getTipoExamen() {
        return "EvaluacionDental";
    }

    public String getEstadoCavidadBucal() {
        return estadoCavidadBucal;
    }

    public void setEstadoCavidadBucal(String estadoCavidadBucal) {
        this.estadoCavidadBucal = estadoCavidadBucal;
    }

    public String getAnomaliasDentales() {
        return anomaliasDentales;
    }

    public void setAnomaliasDentales(String anomaliasDentales) {
        this.anomaliasDentales = anomaliasDentales;
    }

    @Override
    public String toString() {
        return "EvaluacionDental{" +
                "id='" + getId() + '\'' +
                ", fechaRealizacion=" + getFechaRealizacion() +
                ", estadoCavidadBucal='" + estadoCavidadBucal + '\'' +
                ", anomaliasDentales='" + anomaliasDentales + '\'' +
                ", resultados='" + getResultados() + '\'' +
                ", tratamientoAdministrado='" + getTratamientoAdministrado() + '\'' +
                '}';
    }
}