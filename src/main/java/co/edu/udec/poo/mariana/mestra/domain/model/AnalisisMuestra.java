package co.edu.udec.poo.mariana.mestra.domain.model;

import java.time.LocalDate;

public class AnalisisMuestra extends ExamenMedico {
    private String tipoMuestra;
    private String hallazgosLaboratorio;

    public AnalisisMuestra() {
        super();
    }

    public AnalisisMuestra(String id, LocalDate fechaRealizacion, String resultados,
                           String tratamientoAdministrado, HistorialMedico historialMedico,
                           String tipoMuestra, String hallazgosLaboratorio) {
        super(id, fechaRealizacion, resultados, tratamientoAdministrado, historialMedico);
        this.tipoMuestra = tipoMuestra;
        this.hallazgosLaboratorio = hallazgosLaboratorio;
    }

    @Override
    public String getTipoExamen() {
        return "AnalisisMuestra";
    }

    public String getTipoMuestra() {
        return tipoMuestra;
    }

    public void setTipoMuestra(String tipoMuestra) {
        this.tipoMuestra = tipoMuestra;
    }

    public String getHallazgosLaboratorio() {
        return hallazgosLaboratorio;
    }

    public void setHallazgosLaboratorio(String hallazgosLaboratorio) {
        this.hallazgosLaboratorio = hallazgosLaboratorio;
    }

    @Override
    public String toString() {
        return "AnalisisMuestra{" +
                "id='" + getId() + '\'' +
                ", fechaRealizacion=" + getFechaRealizacion() +
                ", tipoMuestra='" + tipoMuestra + '\'' +
                ", hallazgosLaboratorio='" + hallazgosLaboratorio + '\'' +
                ", resultados='" + getResultados() + '\'' +
                ", tratamientoAdministrado='" + getTratamientoAdministrado() + '\'' +
                '}';
    }
}