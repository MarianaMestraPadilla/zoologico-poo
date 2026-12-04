package co.edu.udec.poo.mariana.mestra.domain.model;

import java.time.LocalDate;

public class ChequeoFisico extends ExamenMedico {
    private String inspeccionVisual;
    private String palpacionTejidos;
    private String auscultacionOrganos;
    private String signosVitales;

    public ChequeoFisico() {
        super();
    }

    public ChequeoFisico(String id, LocalDate fechaRealizacion, String resultados,
                         String tratamientoAdministrado, HistorialMedico historialMedico,
                         String inspeccionVisual, String palpacionTejidos,
                         String auscultacionOrganos, String signosVitales) {
        super(id, fechaRealizacion, resultados, tratamientoAdministrado, historialMedico);
        this.inspeccionVisual = inspeccionVisual;
        this.palpacionTejidos = palpacionTejidos;
        this.auscultacionOrganos = auscultacionOrganos;
        this.signosVitales = signosVitales;
    }

    @Override
    public String getTipoExamen() {
        return "ChequeoFisico";
    }

    public String getInspeccionVisual() {
        return inspeccionVisual;
    }

    public void setInspeccionVisual(String inspeccionVisual) {
        this.inspeccionVisual = inspeccionVisual;
    }

    public String getPalpacionTejidos() {
        return palpacionTejidos;
    }

    public void setPalpacionTejidos(String palpacionTejidos) {
        this.palpacionTejidos = palpacionTejidos;
    }

    public String getAuscultacionOrganos() {
        return auscultacionOrganos;
    }

    public void setAuscultacionOrganos(String auscultacionOrganos) {
        this.auscultacionOrganos = auscultacionOrganos;
    }

    public String getSignosVitales() {
        return signosVitales;
    }

    public void setSignosVitales(String signosVitales) {
        this.signosVitales = signosVitales;
    }

    @Override
    public String toString() {
        return "ChequeoFisico{" +
                "id='" + getId() + '\'' +
                ", fechaRealizacion=" + getFechaRealizacion() +
                ", inspeccionVisual='" + inspeccionVisual + '\'' +
                ", palpacionTejidos='" + palpacionTejidos + '\'' +
                ", auscultacionOrganos='" + auscultacionOrganos + '\'' +
                ", signosVitales='" + signosVitales + '\'' +
                ", resultados='" + getResultados() + '\'' +
                ", tratamientoAdministrado='" + getTratamientoAdministrado() + '\'' +
                '}';
    }
}