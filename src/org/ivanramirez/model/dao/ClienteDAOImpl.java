
package org.ivanramirez.model.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import org.ivanramirez.model.Cliente;
import org.ivanramirez.model.conexion.Conexion;

public class ClienteDAOImpl implements ClienteDAO {

    @Override
    public boolean insertar(Cliente cliente) {

        String sql = "INSERT INTO clientes (cedula, nombre_cliente, direccion) VALUES (?, ?, ?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, cliente.getCedula());
            ps.setString(2, cliente.getNombreCliente());
            ps.setString(3, cliente.getDireccion());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error insertar: " + e.getMessage());
        }

        return false;
    }

    @Override
    public List<Cliente> listar() {

        List<Cliente> clientes = new ArrayList<>();

        String consulta = "SELECT * FROM vista_clientes";

        try (
                Connection conexion = Conexion.conectar();
                PreparedStatement ps = conexion.prepareStatement(consulta);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                clientes.add(
                        new Cliente(
                                rs.getInt("cedula"),
                                rs.getString("nombre_cliente"),
                                rs.getString("direccion")
                        )
                );
            }

        } catch (SQLException e) {

            System.err.println("Error al listar clientes: "
                    + e.getMessage());

        }

        return clientes;
    }

    @Override
    public Cliente buscar(int cedula) {

        String sql = "SELECT * FROM clientes WHERE cedula = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, cedula);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new Cliente(
                        rs.getInt("cedula"),
                        rs.getString("nombre_cliente"),
                        rs.getString("direccion")
                );
            }

        } catch (SQLException e) {
            System.err.println("Error buscar: " + e.getMessage());
        }

        return null;
    }

    @Override
    public boolean actualizar(Cliente cliente) {

        String sql = "UPDATE clientes SET nombre_cliente = ?, direccion = ? WHERE cedula = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cliente.getNombreCliente());
            ps.setString(2, cliente.getDireccion());
            ps.setInt(3, cliente.getCedula());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error actualizar: " + e.getMessage());
        }

        return false;
    }

    @Override
    public boolean eliminar(int cedula) {

        String sql = "DELETE FROM clientes WHERE cedula = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, cedula);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error eliminar: " + e.getMessage());
        }

        return false;
    }
}