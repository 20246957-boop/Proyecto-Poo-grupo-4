package PROYECTO;
public abstract class Empleado {
    protected String dni;
    protected String nombres;
    protected String apellidos;
    protected String user;
    protected String contraseña;
    
    public Empleado(String dni, String nombres, String apellidos, String user, String contraseña) {
        this.dni = dni;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.user = user;
        this.contraseña = contraseña;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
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

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public abstract String getrol();
}
