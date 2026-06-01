
package org.ivanramirez.view;

import java.util.Scanner;
import org.ivanramirez.controller.ClienteController;

public class MenuPrincipal {

    private final Scanner leer = new Scanner(System.in);

    public void iniciarSistema() {

        int op;

        do {

            System.out.println("\n=== TALLER MECANICO ===");
            System.out.println("1. Clientes");
            System.out.println("2. Salir");
            System.out.print("Opción: ");

            op = Integer.parseInt(leer.nextLine());

            switch (op) {

                case 1:
                    ClientesView vista = new ClientesView();
                    ClienteController ctrl = new ClienteController(vista);
                    ctrl.iniciar();
                    break;

                case 2:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Inválido");
            }

        } while (op != 2);
    }
}
