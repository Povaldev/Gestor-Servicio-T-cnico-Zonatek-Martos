package Modelo;

public class GestionReparaciones {

    public Reparacion[] reparaciones;
    public int cantidadReparaciones;

    public GestionReparaciones(int cantidadReparacionesMax) {
        this.cantidadReparaciones = 0;
        this.reparaciones = new Reparacion[cantidadReparacionesMax];
    }

    public void nuevaReparacion(Reparacion reparacion) {
        reparaciones[cantidadReparaciones++] = reparacion;
    }

    public int devuelvePosPorID(String idReparacion) {
        for (int i = 0; i < cantidadReparaciones; i++) {
            if (reparaciones[i].getIdReparacion().equals(idReparacion)) return i;
        }
        return -1;
    }
}
