package PROYECTO;

public class Vehiculo {
    private String placa;
    private String marca;
    private String modelo;
    private int año;
    private String tipo;
    private Cliente dueñov;
    public Vehiculo(String placa, String marca, String modelo, int año, String tipo, Cliente dueñov) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.año = año;
        this.tipo = tipo;
        this.dueñov = dueñov;
    }
    public String getPlaca() {
        return placa;
    }
    public void setPlaca(String placa) {
        this.placa = placa;
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public int getAño() {
        return año;
    }
    public void setAño(int año) {
        this.año = año;
    }
    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public Cliente getDueñov() {
        return dueñov;
    }
    public void setDueñov(Cliente dueñov) {
        this.dueñov = dueñov;
    }
    
}
