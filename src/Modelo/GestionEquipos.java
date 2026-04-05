package Modelo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;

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

    public void guardarEquipos() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("equipos.csv"))) {
            pw.println("numSerie,nifCliente,tipo,marca,modelo,activo");

            for (int i = 0; i < cantEquipos; i++) {
                Equipo e = equipos[i];
                pw.println(
                        e.getNumSerie() + "," +
                                e.getNifCliente() + "," +
                                e.getTipo() + "," +
                                e.getMarca() + "," +
                                e.getModelo() + "," +
                                e.isActivo()
                );
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void cargarEquipos() {
        cantEquipos = 0;

        try (BufferedReader br = new BufferedReader(new FileReader("equipos.csv"))) {
            br.readLine();

            String linea;
            while ((linea = br.readLine()) != null) {
                String[] e = linea.split(",");

                Equipo eq = new Equipo(
                        e[0],
                        e[1],
                        e[2],
                        e[3],
                        e[4],
                        Boolean.parseBoolean(e[5])
                );

                if (cantEquipos < equipos.length) {
                    equipos[cantEquipos++] = eq;
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }



    // CRUD de Equipo -------------------------------------------------
    public void altaAEquipo(Equipo equipo){
        equipos[cantEquipos++] = equipo;
    }

    public void bajaAEquipo(int posicion){
        equipos[posicion].setActivo(false);
    }

    public String listarEquipos(){
        String muestra = "\n**** LISTADO DE TODOS LOS EQUIPOS ****\n";
        for (int i = 0; i < getCantEquipos(); i++) {
            muestra += equipos[i].toString();
        }
        return muestra;
    }

    public String listarEquiposPorCliente(String nifCliente){
        String muestra = "\n **** FILTRADO POR CLIENTE (Nif: " + nifCliente + ") ****\n";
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
