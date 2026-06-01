
package org.ivanramirez.view;

import java.util.List;
import java.util.Scanner;
import org.ivanramirez.model.Cliente;

public class ClientesView {

    private final Scanner leer = new Scanner(System.in);

    public int mostrarMenu() {

        System.out.println("\n--- GESTION DE CLIENTES ---");
        System.out.println("1. Registrar");
        System.out.println("2. Listar");
        System.out.println("3. Buscar");
        System.out.println("4. Actualizar");
        System.out.println("5. Eliminar");
        System.out.println("6. Regresar");
        System.out.print("Opcion: ");

        return Integer.parseInt(leer.nextLine());
    }

    public Cliente solicitarCliente() {

        System.out.print("Cedula: ");
        int cedula = Integer.parseInt(leer.nextLine());

        System.out.print("Nombre: ");
        String nombre = leer.nextLine();

        System.out.print("Direccion: ");
        String direccion = leer.nextLine();

        return new Cliente(cedula, nombre, direccion);
    }

    public int solicitarCedula() {

        System.out.print("Ingrese cedula: ");
        return Integer.parseInt(leer.nextLine());
    }

    public void mostrarTodos(List<Cliente> clientes) {

        System.out.println("\n=== LISTA DE CLIENTES ===");

        for (Cliente c : clientes) {

            System.out.println(
                    c.getCedula() + " | "
                    + c.getNombreCliente() + " | "
                    + c.getDireccion()
            );
        }
    }

    public void mostrarCliente(Cliente c) {

        System.out.println("\n=== CLIENTE ===");
        System.out.println("Cedula: " + c.getCedula());
        System.out.println("Nombre: " + c.getNombreCliente());
        System.out.println("Direccion: " + c.getDireccion());
    }

    public void mostrarMensaje(String mensaje) {

        System.out.println(mensaje);
    }
}