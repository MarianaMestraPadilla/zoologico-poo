package co.edu.udec.poo.mariana.mestra.domain.model;

public class Habitat {
    private String id;
    private String nombre;
    private String clima;
    private String tipoVegetacionPredominante;
    private String continentes;
    private double extensionMetrosCuadrados;

    public Habitat() {
    }

    public Habitat(String id, String nombre, String clima, String tipoVegetacionPredominante,
                   String continentes, double extensionMetrosCuadrados) {
        this.id = id;
        this.nombre = nombre;
        this.clima = clima;
        this.tipoVegetacionPredominante = tipoVegetacionPredominante;
        this.continentes = continentes;
        this.extensionMetrosCuadrados = extensionMetrosCuadrados;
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

    public String getClima() {
        return clima;
    }

    public void setClima(String clima) {
        this.clima = clima;
    }

    public String getTipoVegetacionPredominante() {
        return tipoVegetacionPredominante;
    }

    public void setTipoVegetacionPredominante(String tipoVegetacionPredominante) {
        this.tipoVegetacionPredominante = tipoVegetacionPredominante;
    }

    public String getContinentes() {
        return continentes;
    }

    public void setContinentes(String continentes) {
        this.continentes = continentes;
    }

    public double getExtensionMetrosCuadrados() {
        return extensionMetrosCuadrados;
    }

    public void setExtensionMetrosCuadrados(double extensionMetrosCuadrados) {
        this.extensionMetrosCuadrados = extensionMetrosCuadrados;
    }

    @Override
    public String toString() {
        return "Habitat{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", clima='" + clima + '\'' +
                ", tipoVegetacionPredominante='" + tipoVegetacionPredominante + '\'' +
                ", continentes='" + continentes + '\'' +
                ", extensionMetrosCuadrados=" + extensionMetrosCuadrados +
                '}';
    }
}
