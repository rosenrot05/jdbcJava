/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

/**
 *
 * @author cript
 */


import java.util.Scanner;

public class VistaCancha {
    private Scanner scanner;

    public VistaCancha() {
        scanner = new Scanner(System.in);
    }

    public String pedirNombre() {
        System.out.print("Ingrese el nombre de la cancha: ");
        return scanner.nextLine();
    }

    public String pedirDeporte() {
        System.out.print("Ingrese el deporte (ej. Fútbol, Tenis): ");
        return scanner.nextLine();
    }

    public int pedirCapacidad() {
        System.out.print("Ingrese la capacidad (número de jugadores): ");
        return Integer.parseInt(scanner.nextLine());
    }
    
    public int pedirId() {

    System.out.print("Ingrese el ID: ");

    return Integer.parseInt(scanner.nextLine());
}

    public void mostrarMensaje(String mensaje) {
        System.out.println(">>> " + mensaje);
    }
    
public int mostrarMenu() {

    System.out.println("\n===== MENU =====");
    System.out.println("1. Registrar cancha");
    System.out.println("2. Consultar canchas");
    System.out.println("3. Actualizar cancha");
    System.out.println("4. Eliminar cancha");
    System.out.println("5. Salir");

    System.out.print("Seleccione una opción: ");

    return Integer.parseInt(scanner.nextLine());
    }
}