package PROYECTO;
public class Gestiontaller {
    private Empleado[] nrodeempleados = new Empleado[10];
    private Bahiatrabajo[] nrodebahias = new Bahiatrabajo[10];
    private Cliente[] nrodeclientes = new Cliente[10];
    private Vehiculo[] nrodevehiculos = new Vehiculo[10];
    private Servicio[] nrodeserv = new Servicio[10];
    private Cita[] nrodecitas = new Cita[10];
    private Ordentrabajo[] nrodeordenes = new Ordentrabajo[10];
    private int cantdeempleados = 0;
    private int cantdebahias = 0;
    private int cantdeclientes = 0;
    private int cantdevehiculos = 0; 
    private int cantdeservicios = 0;
    private int cantdecitas = 0;
    private int cantdeordenes = 0;
    public Gestiontaller(){//cada login nuevo (para registrar cualquier empleado, debe hacerse manualmente aqui)
        Administrador admin = new Administrador("00000000", "Admin", "Principal", "admin", "1234");
        Asesordeserv asesor = new Asesordeserv("821721908", "Luis", "Suarez", "Luigi", "9876"); //nuevo login
        Mecanico mecanico = new Mecanico("302183901", "Juan", "Perez", "Juancito", "1111");
        nrodeempleados[cantdeempleados] = admin;
        cantdeempleados++;
        nrodeempleados[cantdeempleados] = asesor;//hacer cada que se registre un nuevo login
        cantdeempleados++;
        nrodeempleados[cantdeempleados] = mecanico;
        cantdeempleados++;
    }
    public Empleado login(String usuario, String contraseña){
        for (int i = 0; i < cantdeempleados; i++) {
            if (nrodeempleados[i].getUser().equals(usuario)&&nrodeempleados[i].getContraseña().equals(contraseña)) {
                 return nrodeempleados[i];
            }
        }
        return null;
    }
    
    public boolean esAdmin(Empleado empleadoactivo){
        if (empleadoactivo instanceof Administrador) {
            return true;
        }
        return false;
    }
    public boolean esAsesordeserv(Empleado empleadoactivo){
        if (empleadoactivo instanceof Asesordeserv) {
            return true;
        }else{
            return false;
        }
    }
    public boolean esMecanico(Empleado empleadoactivo){
        if (empleadoactivo instanceof Mecanico) {
            return true;
        }else{
            return false;
        }
    }
    public int buscaempleado(String dni){
        for (int i = 0; i < cantdeempleados; i++) {//fori recorre los empleados que fueron registrados
            if (nrodeempleados[i].getDni().equals(dni)) {//busca segun el dni
                return i;//Encontro la posicion solicitada y la devuelve
            }
        }
        return -1;//No encontro al empleado (se usara el -1 para comparar si existe en otros metodos)
    }
    public boolean registrarempleado(Empleado empleadoactivo, Empleado nuevoempleado){
        if (empleadoactivo.getrol().equals("Administrador")){
        }else{
            return false;//No registrara empleados si no es admin
        }
        if(cantdeempleados>=nrodeempleados.length){
            return false;//Si es que no hay espacio para empleados
        }
        if (buscaempleado(nuevoempleado.getDni())!=-1) {//Verifica si el dni ya existe dentro del arreglo (no puede repetirse)
            return false; //no registrara a un empleado repetido
        }
        //Si ninugna de estas condiciones devuelven false:
        nrodeempleados[cantdeempleados] = nuevoempleado; //Registra al nuevo empleado en el arreglo
        cantdeempleados++;//aumenta el contador de la cantidad en el arreglo (de registrados)
        return true; 
    }
    public boolean modificarempleado(Empleado empleadoactivo, String dni, String nuevonombre, String nuevoapellido, String nuevouser, String nuevacontraseña, String nuevorol){
        if (empleadoactivo.getrol().equals("Administrador")){
        }else{
            return false;//No registrara empleados si no es admin
        }
        int pos = buscaempleado(dni); //Busca al empleado a modificar con el dni
        if (pos ==-1) {
            return false; //si al comparar es -1 (no existe), no procedera
        }
        //si las condiciones se cumplen:
        Empleado empleadomod;
        if (nuevorol.equals("Administrador")) {
            empleadomod = new Administrador(dni, nuevonombre, nuevoapellido, nuevouser, nuevacontraseña);
        }else if (nuevorol.equals("Asesor de servicio")) {
            empleadomod = new Asesordeserv(dni, nuevonombre, nuevoapellido, nuevouser, nuevacontraseña);//En estas 3 partes, se solicita el nuevo rol a poner            
        }else if (nuevorol.equals("Mecanico")) {
            empleadomod = new Mecanico(dni, nuevonombre, nuevoapellido, nuevouser, nuevacontraseña);
        }else{
            return false; //Si el rol escrito es invalido
        }

        nrodeempleados[pos] = empleadomod; //reemplaza empleado antiguo si todo sale bien
        return true;//El proceso fue exitoso
    }
    public boolean eliminarempleado(Empleado empleadoactivo, String dni){
        if (empleadoactivo.getrol().equals("Administrador")){
        }else{
            return false;//No registrara empleados si no es admin
        }
        int pos = buscaempleado(dni);//Busca empleado por DNI
        if (pos==-1) {//Verifica si el empleado no existe (comparando con el -1 puesto antes)
            return false;//No lo elimina si no lo encuentra
        }
        for (int i = pos; i < cantdeempleados-1; i++) {//Recorre desde la posicion eliminada
            nrodeempleados[i] = nrodeempleados[i+1];//Mueve a los empleados a la izquierda
        }
        nrodeempleados[cantdeempleados-1] = null; //Limpia la ultima posicion 
        cantdeempleados--;//Disminuye la cantidad de empleados cada q borra
        return true; //La eliminacion se hizo exitosamente
    }
    public int getcantdeempleados(){
        return cantdeempleados;//Busca 
    }
    public Empleado getEmpleado(int pos){
        return nrodeempleados[pos]; //Busca empleado segun posicion
    }     
    public int buscabahia(int numero){
        for (int i = 0; i < cantdebahias; i++) {//fori recorre loas bahias registradas
            if (nrodebahias[i].getNumero()==numero) {//los busca segun el numero de bahia
                return i;//Encontro la posicion solicitada y la devuelve
            }
        }
        return -1;//Si no lo encuentra, se usara igualmente un -1 para comparar en otros metodos
    }
    public boolean registrarbahia(Empleado empleadoactivo, Bahiatrabajo bahia){
        if (empleadoactivo.getrol().equals("Administrador")){
        }else{
            return false;
        }
        if (cantdebahias>=nrodebahias.length) {
            return false;
        }
        if (buscabahia(bahia.getNumero())!=-1){
            return false;
        }
        nrodebahias[cantdebahias] = bahia;
        cantdebahias++;
        return true;
    }
    public boolean modificarbahia(Empleado empleadoactivo, int numero, int nuevacapacidad, String nuevotipo, String nuevoestadobahia){
        if (empleadoactivo.getrol().equals("Administrador")){
        }else{
            return false;
        }
        int pos = buscabahia(numero);
        if (pos==-1) {
            return false;
        }
        nrodebahias[pos].setCapacidad(nuevacapacidad);
        nrodebahias[pos].setTipo(nuevotipo);
        nrodebahias[pos].setEstadobahia(nuevoestadobahia);
        return true;
    }
    public boolean eliminarbahia(Empleado empleadoactivo, int numero){
        if (empleadoactivo.getrol().equals("Administrador")){
        }else{
            return false;
        }
    int pos = buscabahia(numero);
    if (pos==-1) {
        return false;       
    }
    for (int i = pos; i < cantdebahias-1; i++) {
        nrodebahias[i] = nrodebahias[i+1];
    }
    nrodebahias[cantdebahias-1] = null;
    cantdebahias--;
    return true;
    }
    public boolean bahiadisp(String tipodeserv){
        for (int i = 0; i < cantdebahias; i++) {
            if (nrodebahias[i].getTipo().equals(tipodeserv)&&nrodebahias[i].getEstadobahia().equals("Libre")) {
                return true;
            }
        }
        return false; 
    }
    public Bahiatrabajo obtenerbahiadisp(String tipodeserv){
        for (int i = 0; i < cantdebahias; i++) {
            if (nrodebahias[i].getTipo().equals(tipodeserv)&&nrodebahias[i].getEstadobahia().equals("Libre")) {
                return nrodebahias[i];
            }
        }
        return null;
    }
    public int getcantdebahias(){
        return cantdebahias;
    }
    public Bahiatrabajo geBahiatrabajo(int posicion){
        return nrodebahias[posicion];
    }
    public int buscarcliente(String dnioruc){
        for (int i = 0; i < cantdeclientes; i++) {
            if (nrodeclientes[i].getDnioruc().equals(dnioruc)) {
                return i;
            }    
        }
        return -1;
    }
    public boolean registrarclientes(Empleado empleadoactivo, Cliente cliente){
        if (empleadoactivo.getrol().equals("Asesor de servicio")){
        }else{
            return false;
        }
        if (cantdeclientes>=nrodeclientes.length) {
            return false;
        }
        if (buscarcliente(cliente.getDnioruc())!=-1) {
            return false;
        }
        nrodeclientes[cantdeclientes] = cliente;
        cantdeclientes++;
        return true;
    }
    public boolean modificarcliente(Empleado empleadoactivo, String dnioruc, String nuevosnombres, String nuevosapellidos, String nuevocontacto){
        if (empleadoactivo.getrol().equals("Asesor de servicio")){
        }else{
            return false;
        }
        int pos = buscarcliente(dnioruc);
        if (pos==-1) {
            return false;
        }
        nrodeclientes[pos].setNombres(nuevosnombres);
        nrodeclientes[pos].setApellidos(nuevosapellidos);
        nrodeclientes[pos].setContactos(nuevocontacto);
        return true;
    }
    public void eliminarvehiculocliente(String dnioruc){
        for (int i = 0; i < cantdevehiculos; i++) {
            if (nrodevehiculos[i].getDueñov().getDnioruc().equals(dnioruc)) {
                
            }
        }
    }
    public void eliminarvehiculosdeclienteregistrado(String dnioruc){
        for (int i = 0; i < cantdevehiculos; i++) {
            if (nrodevehiculos[i].getDueñov().getDnioruc().equals(dnioruc)) {
                eliminarvehiculosys(nrodevehiculos[i].getPlaca());
                i--;
            }
        }
    }
    public boolean eliminarcliente(Empleado empleadoactivo, String dnioruc){
        if (empleadoactivo.getrol().equals("Asesor de servicio")){
        }else{
            return false;
        }
        int pos = buscarcliente(dnioruc);
        if (pos ==-1) {
            return false;
        }
        eliminarvehiculosdeclienteregistrado(dnioruc);
        for (int i = pos; i < cantdeclientes-1; i++) {
            nrodeclientes[i] = nrodeclientes[i+1];
        }
        nrodeclientes[cantdeclientes-1] = null;
        cantdeclientes--;
        return true;
    }
    /////////////////
    public int buscarvehiculo(String placa){
        for (int i = 0; i < cantdevehiculos; i++) {
            if (nrodevehiculos[i].getPlaca().equals(placa)) {
                return i;
            }
        }
        return -1;
    }
    public boolean registrarvehiculo(Empleado empleadoactivo, String dnirucdueño, String placa, String marca, String modelo, int año, String tipo){
        if (empleadoactivo.getrol().equals("Asesor de servicio")){
        }else{
            return false;
        }
        if (cantdevehiculos>=nrodevehiculos.length) {
            return false;
        }
        if (buscarvehiculo(placa)!=-1) {
            return false;
        }
        int poscliente = buscarcliente(dnirucdueño);
        if (poscliente==-1) {
            return false;
        }
        Vehiculo vehic = new Vehiculo(placa, marca, modelo, año, tipo, nrodeclientes[poscliente]);
        nrodevehiculos[cantdevehiculos] = vehic;
        cantdevehiculos++;
        return true;
    }
    public boolean modificarvehiculo(Empleado empleadoactivo, String placa, String nuevamarca, String nuevomodelo, int nuevoaño, String nuevotipo, String nuevodnioruccliente){
        if (empleadoactivo.getrol().equals("Asesor de servicio")){
        }else{
            return false;
        }
        int posvehiculo = buscarvehiculo(placa);
        if (posvehiculo == -1) {
            return false;
        }
        int poscliente = buscarcliente(nuevodnioruccliente);
        if (poscliente==-1) {
            return false;
        }
        nrodevehiculos[posvehiculo].setMarca(nuevamarca);
        nrodevehiculos[posvehiculo].setModelo(nuevomodelo);
        nrodevehiculos[posvehiculo].setAño(nuevoaño);
        nrodevehiculos[posvehiculo].setTipo(nuevotipo);
        nrodevehiculos[posvehiculo].setDueñov(nrodeclientes[poscliente]);
        return true;
    }
    public boolean eliminarvehiculo(Empleado empleadoactivo, String placa){
        if (empleadoactivo.getrol().equals("Asesor de servicio")){
        }else{
            return false;
        }
        int pos = buscarvehiculo(placa);
        if (pos==-1) {
            return false;
        }
        for (int i = pos; i < cantdevehiculos-1; i++) {
            nrodevehiculos[i] = nrodevehiculos[i+1];
        }
        nrodevehiculos[cantdevehiculos-1] = null;
        cantdevehiculos--;
        return true;
    }
    public int getcantdeclientes(){
        return cantdeclientes;
    }
    public Cliente getcliente(int pos){
        return nrodeclientes[pos];
    }
    public int getcantdevehiculos(){
        return cantdevehiculos;
    }
    public Vehiculo getVehiculo(int pos){
        return nrodevehiculos[pos];
    }
    public boolean eliminarvehiculosys(String placa){//Usado por el sistema al eliminar un cliente, solo usado en ese caso especifico
        int pos = buscarvehiculo(placa);
        if (pos ==-1) {
            return false;
        }
        for (int i = pos; i < cantdevehiculos-1; i++) {
            nrodevehiculos[i] = nrodevehiculos[i+1];
        }
        nrodevehiculos[cantdevehiculos-1] = null;
        cantdevehiculos--;
        return true;
    }
    public int buscaservicio(String nombre){
        for (int i = 0; i < cantdeservicios; i++) {
            if(nrodeserv[i].getNombre().equals(nombre)){
                return i;
            }
        }
        return -1;
    }
    public boolean registrarservicio(Empleado empleadoactivo, Servicio servicio){
        if (empleadoactivo.getrol().equals("Administrador")){
        }else{
            return false;
        }
        if (cantdeservicios>=nrodeserv.length) {
            return false;
        }
        if(buscaservicio(servicio.getNombre())!=-1){
            return false;
        }
        nrodeserv[cantdeservicios] = servicio;
        cantdeservicios++;
        return true;
    }
    public boolean modificarservicio(Empleado empleadoactivo, String nombre, String nuevonombre, double nuevoprecio){
        if (empleadoactivo.getrol().equals("Administrador")){
        }else{
            return false;
        }
        int pos = buscaservicio(nombre);
        if (pos==-1) {
            return false;
        }
        nrodeserv[pos].setNombre(nuevonombre);
        nrodeserv[pos].setPrecio(nuevoprecio);
        return true;
    }
    public boolean eliminarservicio(Empleado empleadoactivo, String nombre){
        if (empleadoactivo.getrol().equals("Administrador")){
        }else{
            return false;
        }
        int pos = buscaservicio(nombre);
        if (pos == -1) {
            return false;
        }
        for (int i = pos; i < cantdeservicios-1; i++) {
            nrodeserv[i] = nrodeserv[i+1];
        }
        nrodeserv[cantdeservicios-1] = null;
        cantdeservicios--;
        return true;
    }
    public int getcantdeservicios(){
        return cantdeservicios;
    }
    public Servicio getServicio(int pos){
        return nrodeserv[pos];
    }
    public int buscacita(String placa, int fecha){
        for (int i = 0; i < cantdecitas; i++) {
            if (nrodecitas[i].getVehiculo().getPlaca().equals(placa)&&nrodecitas[i].getFecha()==fecha) {
                return i;
            }
        }
        return -1;
    }
    public boolean tipodeservvalido(String tiposervicio){
        for (int i = 0; i < cantdebahias; i++) {
            if (nrodebahias[i].getTipo().equals(tiposervicio)) {
                return true;
            }
        }
        return false;
    }
    public boolean crearcita(Empleado empleadoactivo, String dnioruccliente, String placa, String nombreservicio, int fecha, String tiposervicio){
        if (empleadoactivo.getrol().equals("Asesor de servicio")){
        }else{
            return false;
        }
        if (cantdecitas>= nrodecitas.length) {
            return false;
        }
        int poscliente = buscarcliente(dnioruccliente);
        if (poscliente==-1) {
            return false;
        }
        int posvehiculo = buscarvehiculo(placa);
        if (posvehiculo == -1) {
            return false;
        }
        if (nrodevehiculos[posvehiculo].getDueñov().getDnioruc().equals(dnioruccliente)==false) {
            return false;
        }
        int posservicio = buscaservicio(nombreservicio);
        if (posservicio==-1) {
            return false;
        }
        if (tipodeservvalido(tiposervicio)==false) {
            return false;
        }
        if (bahiadisp(tiposervicio)==false) {
            return false;
        }
        
        if (buscacita(placa, fecha)!=-1) {
            return false;
        }
        Cita cita = new Cita(nrodeclientes[poscliente], nrodevehiculos[posvehiculo], nrodeserv[posservicio], fecha, tiposervicio);
        nrodecitas[cantdecitas] = cita;
        cantdecitas++;
        return true;
    }
    public int getcantdecitas(){
        return cantdecitas;
    }
    public Cita getcita(int pos){
        return nrodecitas[pos]; 
    }
    public int buscarorden(int nrodeorden){
        for (int i = 0; i < cantdeordenes; i++) {
            if (nrodeordenes[i].getNrodeorden() == nrodeorden) {
                return i;
            }
        }
        return -1;
    }
    public boolean citaconorden(String placa, int fecha){
        for (int i = 0; i < cantdeordenes; i++) {
            if (nrodeordenes[i].getVehiculoatend().getPlaca().equals(placa)&& nrodeordenes[i].getCitaord().getFecha()==fecha && nrodeordenes[i].getEstadodeorden().equals("Entregada") ==false) {
                return true;    
            }
        }
        return false;
    }
    public boolean registrarrecepcion(Empleado empleadoactivo, String placa, int fechacita, int numerobahia, int fechaingreso){
        if (empleadoactivo.getrol().equals("Asesor de servicio")){
        }else{
            return false;
        }
        if (cantdeordenes>=nrodeordenes.length) {
            return false;
        }
        int poscita = buscacita(placa, fechacita);
        if (poscita==-1) {
            return false;
        }
        if (citaconorden(placa, fechacita)) {
            return false;
        }
        int posbahia = buscabahia(numerobahia);
        if (posbahia==-1) {
            return false;
        }
        if (nrodebahias[posbahia].getEstadobahia().equals("Libre")==false) { //bahia libre?
            return false;
        }
        if (nrodebahias[posbahia].getTipo().equals(nrodecitas[poscita].getTiposervicio())==false) { //bahia coincide con tipo de serv?
            return false;    
        }
        int nrodeorden = cantdeordenes +1;
        Ordentrabajo orden = new Ordentrabajo(nrodeorden, nrodecitas[poscita], nrodebahias[posbahia], fechaingreso);
        nrodeordenes[cantdeordenes] = orden;
        cantdeordenes++;
        nrodebahias[posbahia].setEstadobahia("Ocupada");
        nrodecitas[poscita].setEstado("En atencion");
        return true;
    }
    public boolean estadofinalbahiavalid(String estado){ //usado para la entrega
        if (estado.equals("Libre")) {
            return true;
        }
        if (estado.equals("En mantenimiento")) {
            return true;
        }
        return false;
    }
    public boolean registrarentrega(Empleado empleadoactivo, int nrodeorden, int fechaentrega, String estadofinalbahia){
        if (empleadoactivo.getrol().equals("Asesor de servicio")){
        }else{
            return false;
        }
        int posorden = buscarorden(nrodeorden);
        if (posorden==-1) {
            return false;
        }
        if (nrodeordenes[posorden].getEstadodeorden().equals("Entregada")) {
            return false;
        }
        if (estadofinalbahiavalid(estadofinalbahia)==false) {
            return false;
        }
        nrodeordenes[posorden].setFechaentrega(fechaentrega);
        nrodeordenes[posorden].setEstadodeorden("Entregada");
        nrodeordenes[posorden].getBahiaasignada().setEstadobahia(estadofinalbahia);
        nrodeordenes[posorden].getCitaord().setEstado("Atendida");
        nrodeordenes[posorden].calcularfactura();
        return true;
    }
    public int getCantdeordenes(){
        return cantdeordenes;
    }
    public Ordentrabajo getorden(int pos){
        return nrodeordenes[pos];
    }
    public boolean registrarservicioenorden(Empleado empleadoactivo, int nrodeorden, String nombreservicio, int cantidad){
        if (empleadoactivo.getrol().equals("Mecanico")){
        }else{
            return false;
        }
        if (cantidad<=0) {
            return false;
        }
        int posorden = buscarorden(nrodeorden);
        if (posorden==-1) {
            return false;
        }
        if (nrodeordenes[posorden].getEstadodeorden().equals("En atencion")==false) {
            return false;
        }
        int posservicio = buscaservicio(nombreservicio);
        if (posservicio==-1) {
            return false;
        }
        Serviciorealizado serviciorealizado = new Serviciorealizado(nrodeserv[posservicio], cantidad);
        return nrodeordenes[posorden].agregarservrealizado(serviciorealizado);
    }
    public boolean registrarrepuestoenorden(Empleado empleadoactivo, int nrodeorden, String nombrerepuesto, double cantidad, double preciounitario){
         if (empleadoactivo.getrol().equals("Mecanico")){
        }else{
            return false;
        }
        if (cantidad<=0) {
            return false;
        }
        if (preciounitario<=0) {
            return false;
        }
        int posorden = buscarorden(nrodeorden);
        if (posorden==-1) {
            return false;
        }
        if (nrodeordenes[posorden].getEstadodeorden().equals("En atencion")==false) {
            return false;
        }
        Repuestoconsumido repuestoconsumido = new Repuestoconsumido(nombrerepuesto, cantidad, preciounitario);
        return nrodeordenes[posorden].agregarpuestoconsum(repuestoconsumido);
    }
    public String reporteocupaciondebahias(){
        String reporte="";
        for (int i = 0; i < cantdebahias; i++) {
            reporte = reporte+"Bahia Nro "+nrodebahias[i].getNumero()+" |Tipo: "+nrodebahias[i].getTipo()+" |Capacidad: "+nrodebahias[i].getCapacidad()+" |Estado: "+nrodebahias[i].getEstadobahia()+"\n";
        }
        return reporte;
    }
    public boolean fechaenrango(int fecha, int fechainicio, int fechafin){
        if (fecha>=fechainicio&&fecha<=fechafin) {
            return true;
        }
        return false;
    }
    public double totalingresosservicios(int fechainicio, int fechafin){
        double total = 0;
        for (int i = 0; i < cantdeordenes; i++) {
            if (nrodeordenes[i].getEstadodeorden().equals("Entregada")&&fechaenrango(nrodeordenes[i].getFechaentrega(), fechainicio, fechafin)) {
                nrodeordenes[i].calcularfactura();
                total = total + nrodeordenes[i].gettotalservicios();
            }
        }
        return total;
    }
    public double totalingresosrepuestos(int fechainicio, int fechafin){
        double total = 0;
        for (int i = 0; i < cantdeordenes; i++) {
            if (nrodeordenes[i].getEstadodeorden().equals("Entregada")&&fechaenrango(nrodeordenes[i].getFechaentrega(), fechainicio, fechafin)) {
                nrodeordenes[i].calcularfactura();
                total = total+nrodeordenes[i].gettotalrepuestos();
            }
        }
        return total;
    }
    public double totalingresos(int fechainicio, int fechafin){
        double totalserv = totalingresosservicios(fechainicio, fechafin);
        double totalrep = totalingresosrepuestos(fechainicio, fechafin);
        return totalserv+totalrep; 
    }
    public String reporteingresos(int fechainicio, int fechafin) {
        double totalserv = totalingresosservicios(fechainicio, fechafin);
        double totalrep = totalingresosrepuestos(fechainicio, fechafin);
        double totalgeneral = totalserv + totalrep;
        return "Reporte de ingresos:\n"+"Desde: "+fechainicio+"\n"+"Hasta: "+fechafin+"\n"+"Total por servicios: S/ "+totalserv+"\n"+"Total por repuestos: S/ "+totalrep+"\n"+"Total general: S/"+totalgeneral+"\n";

    }
}
