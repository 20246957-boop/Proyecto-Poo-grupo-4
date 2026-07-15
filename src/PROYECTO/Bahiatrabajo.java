package PROYECTO;

public class Bahiatrabajo {
    private int numero;
    private int capacidad;
    private String tipo;
    private String estadobahia;
    public Bahiatrabajo(int numero, int capacidad, String tipo, String estadobahia) {
        this.numero = numero;
        this.capacidad = capacidad;
        this.tipo = tipo;
        this.estadobahia = "Libre";
    }
    public int getNumero() {
        return numero;
    }
    public void setNumero(int numero) {
        this.numero = numero;
    }
    public int getCapacidad() {
        return capacidad;
    }
    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }
    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public String getEstadobahia() {
        return estadobahia;
    }
    public void setEstadobahia(String estadobahia) {
        this.estadobahia = estadobahia;
    }
}
