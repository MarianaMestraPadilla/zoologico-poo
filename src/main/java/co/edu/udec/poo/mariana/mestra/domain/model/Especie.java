package co.edu.udec.poo.mariana.mestra.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Especie {
    private String id;
    private String nombreEspanol;
    private String nombreCientifico;
    private String descripcionGeneral;
    private int cantidadIndividuos;
    private Zona zona;
    private List<Habitat> habitats;
    private HistorialMedico historialMedico;

    public Especie() {
        this.habitats = new ArrayList<>();
    }

    public Especie(String id, String nombreEspanol, String nombreCientifico,
                   String descripcionGeneral, int cantidadIndividuos, Zona zona) {
        this.id = id;
        this.nombreEspanol = nombreEspanol;
        this.nombreCientifico = nombreCientifico;
        this.descripcionGeneral = descripcionGeneral;
        this.cantidadIndividuos = cantidadIndividuos;
        this.zona = zona;
        this.habitats = new ArrayList<>();
        if (zona != null) {
            zona.agregarEspecie(this);
        }
    }

    public void agregarHabitat(Habitat habitat) {
        if (habitat != null && !this.habitats.contains(habitat)) {
            this.habitats.add(habitat);
        }
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombreEspanol() {
        return nombreEspanol;
    }

    public void setNombreEspanol(String nombreEspanol) {
        this.nombreEspanol = nombreEspanol;
    }

    public String getNombreCientifico() {
        return nombreCientifico;
    }

    public void setNombreCientifico(String nombreCientifico) {
        this.nombreCientifico = nombreCientifico;
    }

    public String getDescripcionGeneral() {
        return descripcionGeneral;
    }

    public void setDescripcionGeneral(String descripcionGeneral) {
        this.descripcionGeneral = descripcionGeneral;
    }

    public int getCantidadIndividuos() {
        return cantidadIndividuos;
    }

    public void setCantidadIndividuos(int cantidadIndividuos) {
        this.cantidadIndividuos = cantidadIndividuos;
    }

    public Zona getZona() {
        return zona;
    }

    public void setZona(Zona zona) {
        this.zona = zona;
        if (zona != null) {
            zona.agregarEspecie(this);
        }
    }

    public List<Habitat> getHabitats() {
        return habitats;
    }

    public void setHabitats(List<Habitat> habitats) {
        this.habitats = habitats;
    }

    public HistorialMedico getHistorialMedico() {
        return historialMedico;
    }

    public void setHistorialMedico(HistorialMedico historialMedico) {
        this.historialMedico = historialMedico;
    }

    @Override
    public String toString() {
        return "Especie{" +
                "id='" + id + '\'' +
                ", nombreEspanol='" + nombreEspanol + '\'' +
                ", nombreCientifico='" + nombreCientifico + '\'' +
                ", cantidadIndividuos=" + cantidadIndividuos +
                ", zona=" + (zona != null ? zona.getNombre() : "Sin zona") +
                ", habitats=" + (habitats != null ? habitats.size() : 0) +
                '}';
    }
}