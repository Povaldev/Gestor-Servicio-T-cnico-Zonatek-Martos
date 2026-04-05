package Modelo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;

public class GestionRepuestos {
    public Repuesto[] repuestos;
    public int cantRepuestos;

    public GestionRepuestos(int cantMaxRepuestos){
        this.repuestos = new Repuesto[cantMaxRepuestos];
        this.cantRepuestos = 0;
    }

    public int getCantRepuestos() {
        return cantRepuestos;
    }

    public void anadeRepuesto(Repuesto repuesto){
        repuestos[cantRepuestos++] = repuesto;
    }


    public Repuesto[] cargarRepuestos() {
        cantRepuestos = 0;

        try (BufferedReader br = new BufferedReader(new FileReader("repuestos.csv"))) {
            br.readLine(); // cabecera

            String linea;
            while ((linea = br.readLine()) != null) {
                String[] r = linea.split(",");

                Repuesto rep = new Repuesto(
                        r[0],
                        r[1],
                        r[2],
                        Double.parseDouble(r[3]),
                        Integer.parseInt(r[4]),
                        Boolean.parseBoolean(r[5])
                );

                if (cantRepuestos < repuestos.length) {
                    repuestos[cantRepuestos++] = rep;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return repuestos;
    }


    public void guardarRepuestos() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("repuestos.csv"))) {
            pw.println("repuestoID,reparacionID,descripcion,cantidad,precio");

            for (int i = 0; i < cantRepuestos; i++) {
                Repuesto r = repuestos[i];
                pw.println(
                        r.getRepuestoID() + "," +
                                r.getReparacionID() + "," +
                                r.getDescripcion() + "," +
                                r.getCantidad()+ "," +
                                r.getPrecio() + ","
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }



}
