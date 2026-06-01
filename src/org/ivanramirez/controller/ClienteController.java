
package org.ivanramirez.controller;

import java.util.List;
import org.ivanramirez.model.Cliente;
import org.ivanramirez.model.dao.ClienteDAO;
import org.ivanramirez.model.dao.ClienteDAOImpl;
import org.ivanramirez.view.ClientesView;

public class ClienteController {

    private final ClientesView vista;
    private final ClienteDAO dao;

    public ClienteController(ClientesView vista) {

        this.vista = vista;
        this.dao = new ClienteDAOImpl();
    }

    public void iniciar() {

        int opcion;

        do {

            opcion = vista.mostrarMenu();

            switch (opcion) {

                case 1:
                    insertar();
                    break;

                case 2:
                    listar();
                    break;

                case 3:
                    buscar();
                    break;

                case 4:
                    actualizar();
                    break;

                case 5:
                    eliminar();
                    break;

                case 6:
                    System.out.println("Regresando...");
                    break;

                default:
                    System.out.println("Opcion invalida");
            }

        } while (opcion != 6);
    }

    private void insertar() {

        Cliente cliente = vista.solicitarCliente();

        if (dao.insertar(cliente)) {
            vista.mostrarMensaje("Cliente registrado correctamente");
        } else {
            vista.mostrarMensaje("No se pudo registrar");
        }
    }

    private void listar() {

        List<Cliente> lista = dao.listar();

        if (lista.isEmpty()) {
            vista.mostrarMensaje("No hay clientes");
        } else {
            vista.mostrarTodos(lista);
        }
    }

    private void buscar() {

        int cedula = vista.solicitarCedula();

        Cliente cliente = dao.buscar(cedula);

        if (cliente != null) {
            vista.mostrarCliente(cliente);
        } else {
            vista.mostrarMensaje("Cliente no encontrado");
        }
    }

    private void actualizar() {

        Cliente cliente = vista.solicitarCliente();

        if (dao.actualizar(cliente)) {
            vista.mostrarMensaje("Cliente actualizado");
        } else {
            vista.mostrarMensaje("No se pudo actualizar");
        }
    }

    private void eliminar() {

        int cedula = vista.solicitarCedula();

        if (dao.eliminar(cedula)) {
            vista.mostrarMensaje("Cliente eliminado");
        } else {
            vista.mostrarMensaje("No se pudo eliminar");
        }
    }
}