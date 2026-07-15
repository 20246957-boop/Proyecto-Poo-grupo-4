package PROYECTO;

public class Cliente {
    private String dnioruc;
    private String nombres;
    private String apellidos;
    private String contactos;
    public Cliente(String dnioruc, String nombres, String apellidos, String contactos) {
        this.dnioruc = dnioruc;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.contactos = contactos;
    }
    public String getDnioruc() {
        return dnioruc;
    }
    public void setDnioruc(String dnioruc) {
        this.dnioruc = dnioruc;
    }
    public String getNombres() {
        return nombres;
    }
    public void setNombres(String nombres) {
        this.nombres = nombres;
    }
    public String getApellidos() {
        return apellidos;
    }
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }
    public String getContactos() {
        return contactos;
    }
    public void setContactos(String contactos) {
        this.contactos = contactos;
    }
   
}
