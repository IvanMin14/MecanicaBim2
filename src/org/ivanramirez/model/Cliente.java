
package org.ivanramirez.model;

public class Cliente {

    private int cedula;
    private String nombreCliente;
    private String direccion;

    public Cliente() {}

    public Cliente(int cedula, String nombreCliente, String direccion) {
        this.cedula = cedula;
        this.nombreCliente = nombreCliente;
        this.direccion = direccion;
    }

    public int getCedula() { return cedula; }
    public void setCedula(int cedula) { this.cedula = cedula; }

    public String getNombreCliente() { return nombreCliente; }
    public void setNombreCliente(String nombreCliente) { this.nombreCliente = nombreCliente; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
}

