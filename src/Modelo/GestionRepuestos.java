package Modelo;

public class GestionRepuestos {

    public Repuesto[] repuestos;
    private int cantidadRepuestos;

    public GestionRepuestos(int cantidadRepuestosMax){
        this.cantidadRepuestos = 0;
        this.repuestos = new Repuesto[cantidadRepuestosMax];
    }

    public void anadeRepuestos(Repuesto repuesto){
        repuestos[cantidadRepuestos++] = repuesto;
    }
}
