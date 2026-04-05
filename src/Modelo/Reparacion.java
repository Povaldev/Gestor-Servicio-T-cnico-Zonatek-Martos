package Modelo;

import java.time.LocalDate;

public class Reparacion {

    private String idReparacion, numSerieEquipo, diagnostico;
    private LocalDate fechaEntrada;
    private int costeManoObra, cantidadRepuestos;
    private EstadoReparacion estadoReparacion;
    private Repuesto[] repuestos;

    public Reparacion(String numSerieEquipo, String diagnostico, int costeManoObra){
        this.idReparacion = String.valueOf(Controlador.Controlador.generaIDs());
        this.numSerieEquipo = numSerieEquipo;
        this.diagnostico = diagnostico;
        this.fechaEntrada = LocalDate.now();
        this.costeManoObra = costeManoObra;
        this.estadoReparacion = EstadoReparacion.RECIBIDO;
        this.repuestos = new Repuesto[100];
    }

    public String getIdReparacion() {
        return idReparacion;
    }

    public String getNumSerieEquipo() {
        return numSerieEquipo;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public LocalDate getFechaEntrada() {
        return fechaEntrada;
    }

    public int getCosteManoObra() {
        return costeManoObra;
    }

    public int getPrecioTotal(){
        int precioTotal = getCosteManoObra();
        for (int i = 0; i < getCantidadRepuestos(); i++) {
            precioTotal += repuestos[i].getPrecio();
        }
        return precioTotal;
    }

    public EstadoReparacion getEstadoReparacion() {
        return estadoReparacion;
    }

    public int getCantidadRepuestos() {
        return cantidadRepuestos;
    }

    public void setNumSerieEquipo(String numSerieEquipo) {
        this.numSerieEquipo = numSerieEquipo;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public void setCosteManoObra(int costeManoObra) {
        this.costeManoObra = costeManoObra;
    }

    public void setEstadoReparacion(EstadoReparacion estadoReparacion) {
        this.estadoReparacion = estadoReparacion;
    }

    public void setFechaEntrada(LocalDate fechaEntrada) {
        this.fechaEntrada = fechaEntrada;
    }

    public void setCantidadRepuestos(int cantidadRepuestos) {
        this.cantidadRepuestos = cantidadRepuestos;
    }

    public void anadeRepuesto(Repuesto repuesto){
        repuestos[cantidadRepuestos++] = repuesto;
    }

    public String muestraRepuestos(){
        String muestraRepuestos = "";
        for (int i = 0; i < getCantidadRepuestos(); i++) {
            muestraRepuestos += this.repuestos[i].toString();
        }
        return muestraRepuestos;
    }


    public String toString() {
        return "----- Reparación con ID " + this.getIdReparacion() + " -----\n" +
                "ID del Equipo: " + this.getNumSerieEquipo() + "\n" +
                "Diagnóstico: " + this.getDiagnostico() + "\n" +
                "Estado de la reparación: " + this.getEstadoReparacion() + "\n" +
                "Fecha de entrada: " + this.getFechaEntrada() + "\n" +
                "Coste Total: " + this.getPrecioTotal() + " €\n" +
                "----------------------------------\n";
    }
}
