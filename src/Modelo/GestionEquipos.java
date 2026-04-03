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
    public void registraEquipos(Equipo equipo){
        equipos[cantEquipos++] = equipo;
    }

    public void bajaAEquipo(int posicion){
        equipos[posicion].setActivo(false);
    }

    public void altaAEquipo(int posicion){
        equipos[posicion].setActivo(true);
    }


    public int devuelvePosPorNumSerie(String numSerie){
        for (int i = 0; i < getCantEquipos(); i++) {
            if (equipos[i].getNumSerie().equals(numSerie)) return i;
        }
        return -1;
    }


}
