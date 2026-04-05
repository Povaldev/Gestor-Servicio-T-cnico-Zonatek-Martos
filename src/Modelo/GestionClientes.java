package Modelo;

import javax.swing.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;

public class GestionClientes {
    public Cliente[] clientes;
    public int cantClientes;

    private BufferedReader lector;
    private String linea;
    private String[] renglones;

    public GestionClientes(int cantClientesMaximos){
        this.cantClientes = 0;
        this.clientes = new Cliente[cantClientesMaximos];
    }


    public Cliente[] cargarClientes() {
        cantClientes = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(Config.CLIENTES_CSV))) {
            br.readLine();

            String linea;
            while ((linea = br.readLine()) != null) {
                String[] c = linea.split(",");

                Cliente cli = new Cliente(
                        c[0],
                        c[1],
                        c[2],
                        c[3],
                        c[4]
                );
                cli.setActivo(Boolean.parseBoolean(c[5]));

                if (cantClientes < clientes.length) {
                    clientes[cantClientes++] = cli;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return clientes;
    }



    public void guardarClientes() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(Config.CLIENTES_CSV))) {
            pw.println("nombre,NIF,telefono,email,tipo,activo");

            for (int i = 0; i < cantClientes; i++) {
                Cliente c = clientes[i];
                pw.println(
                        c.getNombre() + "," +
                                c.getNIF() + "," +
                                c.getTelefono() + "," +
                                c.getEmail() + "," +
                                c.getTipo() + "," +
                                c.isActivo()
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int getCantClientes(){
        return this.cantClientes;
    }


    public void setCantClientes(int cantClientes){
        this.cantClientes = cantClientes;
    }

    // CRUD de cliente -----------------------------------------------------

    public void altaACliente(Cliente cliente){
        clientes[cantClientes++] = cliente;
    }

    public void bajaACliente(int posicion){
        clientes[posicion].setActivo(false);
    }

    public String listarClientes(){
        String muestra = "\n---- LISTADO DE TODOS LOS CLIENTES ----\n";
        for (int i = 0; i < getCantClientes(); i++) {
            muestra += clientes[i].toString();
        }
        return muestra;
    }

    public int devuelvePOSPorNIF(String nif){
        for (int i = 0; i < cantClientes; i++) {
            if (clientes[i].getNIF().equals(nif)) return i;
        }
        return -1;
    }



}
