package Modelo;

public class GestionEquipos {
    Equipo[] equipos;
    int cantEquipos;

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

    public void registraEquipos(Equipo equipo){
        equipos[cantEquipos++] = equipo;
    }


}
