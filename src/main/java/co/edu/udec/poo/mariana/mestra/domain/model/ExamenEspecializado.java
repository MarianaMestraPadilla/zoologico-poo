package co.edu.udec.poo.mariana.mestra.domain.model;

import java.time.LocalDate;

public class ExamenEspecializado extends ExamenMedico {
    private String tipoProcedimiento;
    private String detalleDiagnostico;

    public ExamenEspecializado() {
        super();
    }

    public ExamenEspecializado(String id, LocalDate fechaRealizacion, String resultados,
                               String tratamientoAdministrado, HistorialMedico historialMedico,
                               String tipoProcedimiento, String detalleDiagnostico) {
        super(id, fechaRealizacion, resultados, tratamientoAdministrado, historialMedico);
        this.tipoProcedimiento = tipoProcedimiento;
        this.detalleDiagnostico = detalleDiagnostico;
    }

    @Override
    public String getTipoExamen() {
        return "ExamenEspecializado";
    }

    public String getTipoProcedimiento() {
        return tipoProcedimiento;
    }

    public void setTipoProcedimiento(String tipoProcedimiento) {
        this.tipoProcedimiento = tipoProcedimiento;
    }

    public String getDetalleDiagnostico() {
        return detalleDiagnostico;
    }

    public void setDetalleDiagnostico(String detalleDiagnostico) {
        this.detalleDiagnostico = detalleDiagnostico;
    }

    @Override
    public String toString() {
        return "ExamenEspecializado{" +
                "id='" + getId() + '\'' +
                ", fechaRealizacion=" + getFechaRealizacion() +
                ", tipoProcedimiento='" + tipoProcedimiento + '\'' +
                ", detalleDiagnostico='" + detalleDiagnostico + '\'' +
                ", resultados='" + getResultados() + '\'' +
                ", tratamientoAdministrado='" + getTratamientoAdministrado() + '\'' +
                '}';
    }
}