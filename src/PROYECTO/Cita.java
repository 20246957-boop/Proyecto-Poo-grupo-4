package PROYECTO;

public class Cita {
    private Cliente cliente;
    private Vehiculo vehiculo;
    private Servicio servicio;
    private int fecha;
    private String tiposervicio;
    private String estado;
    public Cita(Cliente cliente, Vehiculo vehiculo, Servicio servicio, int fecha, String tiposervicio) {
        this.cliente = cliente;
        this.vehiculo = vehiculo;
        this.servicio = servicio;
        this.fecha = fecha;
        this.tiposervicio = tiposervicio;
        this.estado = "Pendiente";
    }
    public Cliente getCliente() {
        return cliente;
    }
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    public Vehiculo getVehiculo() {
        return vehiculo;
    }
    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }
    public Servicio getServicio() {
        return servicio;
    }
    public void setServicio(Servicio servicio) {
        this.servicio = servicio;
    }
    public int getFecha() {
        return fecha;
    }
    public void setFecha(int fecha) {
        this.fecha = fecha;
    }
    public String getTiposervicio() {
        return tiposervicio;
    }
    public void setTiposervicio(String tiposervicio) {
        this.tiposervicio = tiposervicio;
    }
    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
    

    
}
