package co.edu.udec.poo.mariana.mestra.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Guia {
    private String id;
    private String nombre;
    private String direccion;
    private String telefono;
    private LocalDate fechaInicio;
    private List<AsignacionGuia> asignaciones;

    public Guia() {
        this.asignaciones = new ArrayList<>();
    }

    public Guia(String id, String nombre, String direccion, String telefono, LocalDate fechaInicio) {
        this.id = id;
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.fechaInicio = fechaInicio;
        this.asignaciones = new ArrayList<>();
    }

    public void agregarAsignacion(AsignacionGuia asignacion) {
        if (asignacion != null && !this.asignaciones.contains(asignacion)) {
            this.asignaciones.add(asignacion);
        }
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public List<AsignacionGuia> getAsignaciones() {
        return asignaciones;
    }

    public void setAsignaciones(List<AsignacionGuia> asignaciones) {
        this.asignaciones = asignaciones;
    }

    @Override
    public String toString() {
        return "Guia{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", direccion='" + direccion + '\'' +
                ", telefono='" + telefono + '\'' +
                ", fechaInicio=" + fechaInicio +
                ", asignaciones=" + (asignaciones != null ? asignaciones.size() : 0) +
                '}';
    }
}