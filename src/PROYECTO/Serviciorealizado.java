package PROYECTO;

public class Serviciorealizado implements Facturable {
    private Servicio servicio;
    private int cantidad;
    public Serviciorealizado(Servicio servicio, int cantidad) {
        this.servicio = servicio;
        this.cantidad = cantidad;
    }
    public Servicio getServicio() {
        return servicio;
    }
    public void setServicio(Servicio servicio) {
        this.servicio = servicio;
    }
    public int getCantidad() {
        return cantidad;
    }
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    @Override
    public double calcularcosto(){
        return servicio.getPrecio()*cantidad;
    }
}
