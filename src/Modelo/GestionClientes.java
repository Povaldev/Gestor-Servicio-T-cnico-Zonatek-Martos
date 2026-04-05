package Modelo;

import javax.swing.*;
import java.io.BufferedReader;
import java.io.FileReader;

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

    // Gestion CSV ----------------------------------------------------------

    public void leerArchivoCSVCliente(String rutaArchivo){
        try{
            lector = new BufferedReader(new FileReader(rutaArchivo));
            while ((linea = lector.readLine()) != null){
                renglones = linea.split(",");
                imprimirLinea();
                System.out.println();
            }
            lector.close();
            linea = null;
            renglones = null;
        } catch (Exception e){
            JOptionPane.showMessageDialog(null, e);
        }
    }

    public void imprimirLinea(){
        for (int i = 0; i < renglones.length; i++) {
            System.out.println(renglones[i] + "  |  ");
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
