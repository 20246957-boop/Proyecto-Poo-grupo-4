package PROYECTO;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        Gestiontaller gestion = new Gestiontaller();
        System.out.println("Usuario: ");
        String usuario = leer.nextLine();
        System.out.println("Contraseña: ");
        String contraseña = leer.nextLine();
        Empleado empleadoactivo = gestion.login(usuario, contraseña);
        if (empleadoactivo==null) {
            System.out.println("Usuario o contraseña incorrectos");
        }else{
            System.out.println("Bienvenido: "+empleadoactivo.getNombres());
            System.out.println("Rol: "+empleadoactivo.getrol());
        }
    }
}