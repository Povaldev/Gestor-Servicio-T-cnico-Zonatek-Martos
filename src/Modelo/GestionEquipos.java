package Modelo;

public class GestionEquipos {
    public Equipo[] equipos;
    private int cantEquipos;

    public GestionEquipos(int cantEquiposMaximos){
        this.equipos = new Equipo[cantEquiposMaximos];
        this.cantEquipos = 0;
    }

    public int getCantEquipos() {
        return cantEquipos;
    }

    public void setCantEquipos(int cantEquipos) {
        this.cantEquipos = cantEquipos;
    }


    // CRUD de Equipo -------------------------------------------------
    public void altaAEquipo(Equipo equipo){
        equipos[cantEquipos++] = equipo;
    }

    public void bajaAEquipo(int posicion){
        equipos[posicion].setActivo(false);
    }

    public String listarEquipos(){
        String muestra = "\n---- LISTADO DE TODOS LOS EQUIPOS ----\n";
        for (int i = 0; i < getCantEquipos(); i++) {
            muestra += equipos[i].toString();
        }
        return muestra;
    }

    public String listarEquiposPorCliente(String nifCliente){
        String muestra = "\n ---- FILTRADO POR CLIENTE (Nif: " + nifCliente + ") ----\n";
        for (int i = 0; i < getCantEquipos(); i++) {
            if (equipos[i].getNifCliente().equals(nifCliente)) muestra += equipos[i].toString();
        }
        return muestra;
    }

    public int devuelvePosPorNumSerie(String numSerie){
        for (int i = 0; i < getCantEquipos(); i++) {
            if (equipos[i].getNumSerie().equals(numSerie)) return i;
        }
        return -1;
    }


}
