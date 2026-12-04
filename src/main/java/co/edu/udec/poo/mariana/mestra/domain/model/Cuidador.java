package co.edu.udec.poo.mariana.mestra.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Cuidador {
    private String id;
    private String nombre;
    private String direccion;
    private String telefono;
    private LocalDate fechaIngreso;
    private List<AsignacionCuidador> asignaciones;

    public Cuidador() {
        this.asignaciones = new ArrayList<>();
    }

    public Cuidador(String id, String nombre, String direccion, String telefono, LocalDate fechaIngreso) {
        this.id = id;
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.fechaIngreso = fechaIngreso;
        this.asignaciones = new ArrayList<>();
    }

    public void agregarAsignacion(AsignacionCuidador asignacion) {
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

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public List<AsignacionCuidador> getAsignaciones() {
        return asignaciones;
    }

    public void setAsignaciones(List<AsignacionCuidador> asignaciones) {
        this.asignaciones = asignaciones;
    }

    @Override
    public String toString() {
        return "Cuidador{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", direccion='" + direccion + '\'' +
                ", telefono='" + telefono + '\'' +
                ", fechaIngreso=" + fechaIngreso +
                ", asignaciones=" + (asignaciones != null ? asignaciones.size() : 0) +
                '}';
    }
}