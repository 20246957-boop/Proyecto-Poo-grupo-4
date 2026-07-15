package PROYECTO;

public class Administrador extends Empleado {

    public Administrador(String dni, String nombres, String apellidos, String user, String contraseña) {
        super(dni, nombres, apellidos, user, contraseña);
    }
    @Override
    public String getrol() {
        return "Administrador";
    }
}
