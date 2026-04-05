package Modelo;

import Controlador.Controlador;

public class Repuesto {

    private String repuestoID, reparacionID, descripcion;
    private int precio, cantidad;

    public Repuesto(String reparacionID, String descripcion, int cantidad, int precio){
        this.repuestoID = String.valueOf(Controlador.generaIDs());
        this.reparacionID = reparacionID;
        this.descripcion = descripcion;
        this.cantidad = cantidad;
        this.precio = precio;
    }

    public String getRepuestoID() {
        return repuestoID;
    }

    public String getReparacionID() {
        return reparacionID;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getCantidad() {
        return cantidad;
    }

    public int getPrecio() {
        return precio;
    }

    public void setRepuestoID(String repuestoID) {
        this.repuestoID = repuestoID;
    }

    public void setReparacionID(String reparacionID) {
        this.reparacionID = reparacionID;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public String toString() {
        return "\n------ Repuesto con ID " + this.repuestoID + " ------\n"+
                "-Descripción: " + this.descripcion + "\n" +
                "-Stock disponible: " + this.cantidad + "\n" +
                "-Precio: " + this.precio + "\n" +
                "------------------------------------\n";
    }
}
