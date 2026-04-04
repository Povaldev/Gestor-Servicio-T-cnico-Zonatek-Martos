package Modelo;

import Controlador.Controlador;

public class Repuesto {

    private String repuestoID;
    private String reparacionID;
    private String descripcion;
    private String cantidad;
    private int precio;

    public Repuesto(String reparacionID, String descripcion, String cantidad, int precio){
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

    public String getCantidad() {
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

    public void setCantidad(String cantidad) {
        this.cantidad = cantidad;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }
}
