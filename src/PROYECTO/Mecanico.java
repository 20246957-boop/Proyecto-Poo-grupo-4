package PROYECTO;

public class Mecanico extends Empleado {

    public Mecanico(String dni, String nombres, String apellidos, String user, String contraseña) {
        super(dni, nombres, apellidos, user, contraseña);
    }
    @Override
    public String getrol() {
        return "Mecanico";
    }
}
