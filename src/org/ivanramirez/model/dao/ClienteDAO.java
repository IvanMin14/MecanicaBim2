
package org.ivanramirez.model.dao;

import java.util.List;
import org.ivanramirez.model.Cliente;


public interface ClienteDAO {
  

    boolean insertar(Cliente cliente);

    List<Cliente> listar();

    Cliente buscar(int cedula);

    boolean actualizar(Cliente cliente);

    boolean eliminar(int cedula);
}

