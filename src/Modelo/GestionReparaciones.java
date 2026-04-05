package Modelo;

public class GestionReparaciones {

    public Reparacion[] reparaciones;
    public int cantidadReparaciones;

    public GestionReparaciones(int cantidadReparacionesMax) {
        this.cantidadReparaciones = 0;
        this.reparaciones = new Reparacion[cantidadReparacionesMax];
    }

    // CRUD de Reparaciones -----------------------------------------------


    public int getCantidadReparaciones() {
        return cantidadReparaciones;
    }

    public void nuevaReparacion(Reparacion reparacion) {
        reparaciones[cantidadReparaciones++] = reparacion;
    }

    public String listarReparaciones(){
        String muestra = "\n---- LISTADO DE TODAS LAS REPARACIONES ----\n";
        for (int i = 0; i < getCantidadReparaciones(); i++) {
            muestra += reparaciones[i].toString();
        }
        return muestra;
    }

    public String listarReparacionesPorEstado(EstadoReparacion estadoReparacion){
        String muestra = "\n---- FILTRADO POR ESTADO (Estado: " + estadoReparacion + " ----\n";
        for (int i = 0; i < getCantidadReparaciones(); i++) {
            if (reparaciones[i].getEstadoReparacion().equals(estadoReparacion)) muestra += reparaciones[i].toString();
        }
        return muestra;
    }

    /// Función que concatena todos los toString de las reparaciones correspondientes
    /// en la variable 'muestra' para posteriormente devolverlos a la función
    /// 'listarReparacionesPorCliente()' en el controlador donde se mostrarán.
    public String listarReparacionesPorCliente(String nifCliente, String[] IDsReparacionesAux, int cantIDsReparacionesAux){
        String muestra = "\n---- FILTRADO POR CLIENTE (Nif: " + nifCliente + ") ----\n";
        for (int i = 0; i < cantIDsReparacionesAux; i++) {
            for (int j = 0; j < getCantidadReparaciones(); j++) {
                if (IDsReparacionesAux[i].equals(reparaciones[i].getIdReparacion())) muestra += reparaciones[i].toString();
            }
        }
        return muestra;
    }



    public int devuelvePosPorID(String idReparacion) {
        for (int i = 0; i < cantidadReparaciones; i++) {
            if (reparaciones[i].getIdReparacion().equals(idReparacion)) return i;
        }
        return -1;
    }
}
