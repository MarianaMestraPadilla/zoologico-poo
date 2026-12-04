package co.edu.udec.poo.mariana.mestra.domain.model;

import java.time.LocalTime;

public class AsignacionGuia {
    private String id;
    private Guia guia;
    private Itinerario itinerario;
    private LocalTime horaInicio;
    private LocalTime horaFin;

    public AsignacionGuia() {
    }

    public AsignacionGuia(String id, Guia guia, Itinerario itinerario,
                          LocalTime horaInicio, LocalTime horaFin) {
        this.id = id;
        this.guia = guia;
        this.itinerario = itinerario;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        if (guia != null) {
            guia.agregarAsignacion(this);
        }
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Guia getGuia() {
        return guia;
    }

    public void setGuia(Guia guia) {
        this.guia = guia;
        if (guia != null) {
            guia.agregarAsignacion(this);
        }
    }

    public Itinerario getItinerario() {
        return itinerario;
    }

    public void setItinerario(Itinerario itinerario) {
        this.itinerario = itinerario;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public LocalTime getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(LocalTime horaFin) {
        this.horaFin = horaFin;
    }

    @Override
    public String toString() {
        return "AsignacionGuia{" +
                "id='" + id + '\'' +
                ", guia=" + (guia != null ? guia.getNombre() : "Sin guia") +
                ", itinerario=" + (itinerario != null ? itinerario.getCodigo() : "Sin itinerario") +
                ", horaInicio=" + horaInicio +
                ", horaFin=" + horaFin +
                '}';
    }
}