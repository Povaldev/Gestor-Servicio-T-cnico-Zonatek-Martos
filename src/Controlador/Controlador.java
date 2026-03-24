package Controlador;

import Modelo.Cliente;
import Modelo.GestionClientes;
import Modelo.GestionEquipos;
import Vista.Vista;

import java.util.Scanner;

public class Controlador {
    Scanner s = new Scanner(System.in);
    private final Vista vista = new Vista();
    private final GestionClientes gestionClientes = new GestionClientes(100);
    private GestionEquipos gestionEquipos = new GestionEquipos(100);

    public void menuGeneral(){
        vista.muestraMensaje(vista.menuGeneral());
        switch (s.nextInt()){
            case 1 -> creaClientes();
            case 2 -> modificaCliente();
            case 3 -> daBajaCliente();
            case 4 -> daAltaCliente();
            case 5 -> registraEquipos();

        }
    }

    public void creaClientes(){
        int posicion;
        String nif, telefono, email, tipo;
        vista.muestraMensaje("--- Registro del Cliente ---\n");
        vista.muestraMensaje("Introduce el nombre completo: ");
        limpiaBuffer();
        String nombreCompleto = s.nextLine();
        do {
            vista.muestraMensaje("Introduce el NIF: ");
            nif = s.nextLine();
            posicion = gestionClientes.devuelvePOSPorNIF(nif);
            if (posicion != -1) vista.muestraMensaje("Este NIF ya esta siendo usado por un cliente registrado\n");
        } while (posicion != -1);
            vista.muestraMensaje("Introduce el teléfono: ");
            telefono = s.next();
            vista.muestraMensaje("Introduce el email: ");
            email = s.next();
            do {
                vista.muestraMensaje("Introduce el tipo (particular/empresa): ");
                tipo = s.next().toLowerCase();
                if (!tipo.equals("particular") && !tipo.equals("empresa")) vista.muestraMensaje("Por favor, introduce el tipo correspondiente\n");
            } while (!tipo.equals("particular") && !tipo.equals("empresa"));
            gestionClientes.registraCliente(new Cliente(nombreCompleto, nif, telefono, email, tipo));
            menuGeneral();
    }

    public void modificaCliente(){
        int opcion;
        vista.muestraMensaje("Introduce el nif del cliente del que desea modificar los datos: ");
        int posicion = gestionClientes.devuelvePOSPorNIF(s.next());
        if (posicion != -1){
            String nombre = "", nif = "", telefono = "", email = "", tipo = "";
            do {
                vista.muestraMensaje(vista.modificaCliente());
                opcion = s.nextInt();
                switch (opcion){
                    case 1:
                        vista.muestraMensaje("Introduce el nuevo nombre completo: ");
                        nombre = s.next();
                        break;
                    case 2:
                        vista.muestraMensaje("Introduce el nuevo nif: ");
                        nif = s.next();
                        break;
                    case 3:
                        vista.muestraMensaje("Introduce el nuevo teléfono: ");
                        telefono = s.next();
                        break;
                    case 4:
                        vista.muestraMensaje("Introduce el nuevo email: ");
                        email = s.next();
                        break;
                    case 5:
                        vista.muestraMensaje("Introduce el tipo de cliente del que se trata : ");
                        tipo = s.next();
                        break;
                    case 6:
                        vista.muestraMensaje("Saliendo...\n");
                        break;
                }
            } while (opcion != 6);

            gestionClientes.modificaCliente(posicion, nombre, nif, telefono, email, tipo);
        } else vista.muestraMensaje("El nif introducido no corresponde a ningún cliente registrado\n");
        menuGeneral();
    }

    private void daBajaCliente(){
        vista.muestraMensaje("Introduce nif del cliente que desea dar de baja: ");
        String nif = s.next();
        int posicion = gestionClientes.devuelvePOSPorNIF(nif);
        if (gestionClientes.clientes[posicion].isActivo()) gestionClientes.bajaACliente(posicion);
        else vista.muestraMensaje("No se puede dar de baja a un cliente inactivo");
        menuGeneral();
    }

    private void daAltaCliente(){
        vista.muestraMensaje("Introduce nif del cliente que desea dar de alta: ");
        String nif = s.next();
        int posicion = gestionClientes.devuelvePOSPorNIF(nif);
        if (gestionClientes.clientes[posicion].isActivo()) vista.muestraMensaje("No se puede dar de alta a un cliente activo");
        else gestionClientes.altaACliente(posicion);
        menuGeneral();
    }

    public void registraEquipos(){

    }














    public void limpiaBuffer(){
        s.nextLine();
    }


}
