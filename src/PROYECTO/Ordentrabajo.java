package PROYECTO;

public class Ordentrabajo {
    private int nrodeorden;
    private Cita citaord; 
    private Vehiculo vehiculoatend; 
    private Cliente clienteord; 
    private Bahiatrabajo bahiaasignada; 
    private int fechaingreso;
    private int fechaentrega; 
    private String estadodeorden;
    private double totalserv;
    private double totalrep;
    private double totalfact;
    private Serviciorealizado[] nroservrealizados = new Serviciorealizado[10];
    private Repuestoconsumido[] nroderepconsumidos = new Repuestoconsumido[10]; 
    private int cantdeservrealiz = 0;
    private int cantderepconsum = 0;
    public Ordentrabajo(int nrodeorden, Cita citaord, Bahiatrabajo bahiaasignada, int fechaingreso){
        this.nrodeorden = nrodeorden;
        this.citaord = citaord;
        this.vehiculoatend = citaord.getVehiculo();
        this.clienteord = citaord.getCliente();
        this.bahiaasignada = bahiaasignada;
        this.fechaingreso = fechaingreso;
        this.fechaentrega = 0; 
        this.estadodeorden = "En atencion";
        this.totalserv = 0;
        this.totalrep = 0;
        this.totalfact = 0;
    }
    public int getNrodeorden() {
        return nrodeorden;
    }
    public void setNrodeorden(int nrodeorden) {
        this.nrodeorden = nrodeorden;
    }
    public Cita getCitaord() {
        return citaord;
    }
    public void setCitaord(Cita citaord) {
        this.citaord = citaord;
    }
    public Vehiculo getVehiculoatend() {
        return vehiculoatend;
    }
    public void setVehiculoatend(Vehiculo vehiculoatend) {
        this.vehiculoatend = vehiculoatend;
    }
    public Cliente getClienteord() {
        return clienteord;
    }
    public void setClienteord(Cliente clienteord) {
        this.clienteord = clienteord;
    }
    public Bahiatrabajo getBahiaasignada() {
        return bahiaasignada;
    }
    public void setBahiaasignada(Bahiatrabajo bahiaasignada) {
        this.bahiaasignada = bahiaasignada;
    }
    public int getFechaingreso() {
        return fechaingreso;
    }
    public void setFechaingreso(int fechaingreso) {
        this.fechaingreso = fechaingreso;
    }
    public int getFechaentrega() {
        return fechaentrega;
    }
    public void setFechaentrega(int fechaentrega) {
        this.fechaentrega = fechaentrega;
    }
    public String getEstadodeorden() {
        return estadodeorden;
    }
    public void setEstadodeorden(String estadodeorden) {
        this.estadodeorden = estadodeorden;
    }
    public boolean agregarservrealizado(Serviciorealizado serviciorealizado){
        if (cantdeservrealiz>=nroservrealizados.length) {
            return false;
        }
        nroservrealizados[cantdeservrealiz] = serviciorealizado;
        cantdeservrealiz++;
        return true;
    }
    public boolean agregarpuestoconsum(Repuestoconsumido repuestoconsumido){
        if (cantderepconsum>=nroderepconsumidos.length) {
            return false;
        }
        nroderepconsumidos[cantderepconsum] = repuestoconsumido;
        cantderepconsum++;
        return true;
    }
    public int getcantserviciosrealizados(){
        return cantdeservrealiz;
    }
    public Serviciorealizado getServiciorealizado(int pos){
        return nroservrealizados[pos];
    }
    public int getcantrepuestosconsum(){
        return cantderepconsum;
    }
    public Repuestoconsumido getRepuestoconsumido(int pos){
        return nroderepconsumidos[pos];
    }
    public double calculartotalservicios(){
        double total = 0;
        for (int i = 0; i < cantdeservrealiz; i++) {
            total = total+nroservrealizados[i].calcularcosto();
        }
        return total;
    }
    public double calculartotalrepuestos(){
        double total = 0;
        for (int i = 0; i < cantderepconsum; i++) {
            total = total+nroderepconsumidos[i].calcularcosto();
        }
        return total;
    }
    public double calcularfactura(){
        totalserv = calculartotalservicios();
        totalrep = calculartotalrepuestos();
        totalfact = totalserv + totalrep;
        return totalfact;
    }
    public double gettotalservicios(){
        return totalserv;
    }
    public double gettotalrepuestos(){
        return totalrep;
    }
    public double getfactura(){
        return totalfact;
    }
}
