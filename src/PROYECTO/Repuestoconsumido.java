package PROYECTO;

public class Repuestoconsumido implements Facturable{
    private String nombre;
    private double cantidad;
    private double preciounit;
    public Repuestoconsumido(String nombre, double cantidad, double preciounit) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.preciounit = preciounit;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public double getCantidad() {
        return cantidad;
    }
    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }
    public double getPreciounit() {
        return preciounit;
    }
    public void setPreciounit(double preciounit) {
        this.preciounit = preciounit;
    }
    @Override
    public double calcularcosto(){
        return cantidad*preciounit;
    }
}
