package PROYECTO;

public class Asesordeserv extends Empleado {

    public Asesordeserv(String dni, String nombres, String apellidos, String user, String contraseña) {
        super(dni, nombres, apellidos, user, contraseña);
    }
    @Override
    public String getrol() {
        return "Asesor de servicio";
    }
}
