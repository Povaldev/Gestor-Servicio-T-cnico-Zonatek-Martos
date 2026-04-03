package Controlador;

import Modelo.Cliente;
import Modelo.Equipo;
import Modelo.GestionClientes;
import Modelo.GestionEquipos;
import Vista.Vista;

import java.util.Scanner;

public class  Controlador {
    Scanner s = new Scanner(System.in);
    private final Vista vista = new Vista();
    private final GestionClientes gestionClientes = new GestionClientes(100);
    private GestionEquipos gestionEquipos = new GestionEquipos(100);

    public void menuGeneral(){
        vista.muestraMensaje(vista.menuGeneral());
        switch (s.nextInt()){
            case 1 -> registraCliente();
            case 2 -> modificaCliente();
            case 3 -> daBajaCliente();
            case 4 -> daAltaCliente();
            case 5 -> registraEquipos();
            case 6 -> modificaEquipo();
            case 7 -> daBajaEquipo();
            case 8 -> daAltaEquipo();
        }
    }

    public void registraCliente(){
        int posicion;
        String nif, telefono, email, tipo;
        vista.muestraMensaje("**** Registro del Cliente ****\n");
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
            do {
                vista.muestraMensaje(vista.modificaCliente());
                opcion = s.nextInt();
                switch (opcion){
                    case 1:
                        vista.muestraMensaje("Introduce el nuevo nif: ");
                        gestionClientes.clientes[posicion].setNIF(s.next());
                        break;
                    case 2:
                        vista.muestraMensaje("Introduce el nuevo nombre completo: ");
                        gestionClientes.clientes[posicion].setNombre(s.nextLine());
                        limpiaBuffer();
                        break;
                    case 3:
                        vista.muestraMensaje("Introduce el nuevo teléfono: ");
                        gestionClientes.clientes[posicion].setTelefono(s.next());
                        break;
                    case 4:
                        vista.muestraMensaje("Introduce el nuevo email: ");
                        gestionClientes.clientes[posicion].setEmail(s.next());
                        break;
                    case 5:
                        vista.muestraMensaje("Introduce el tipo de cliente del que se trata (particular/empresa): ");
                        gestionClientes.clientes[posicion].setTipo(s.next());
                        break;
                    case 6:
                        vista.muestraMensaje("Saliendo...\n");
                        break;
                }
            } while (opcion != 6);
        } else vista.muestraMensaje("El nif introducido no corresponde a ningún cliente registrado\n");
        menuGeneral();
    }

    private void daBajaCliente(){
        vista.muestraMensaje("Introduce nif del cliente que desea dar de baja: ");
        String nif = s.next();
        int posicion = gestionClientes.devuelvePOSPorNIF(nif);
        if (posicion != -1){
            if (gestionClientes.clientes[posicion].isActivo()){
                gestionClientes.bajaACliente(posicion);
                vista.muestraMensaje("Cliente dado de baja con éxito\n");
            }
            else vista.muestraMensaje("No se puede dar de baja a un cliente inactivo\n");
        } else vista.muestraMensaje("El cliente introducido no existe\n");

        menuGeneral();
    }

    private void daAltaCliente(){
        vista.muestraMensaje("Introduce nif del cliente que desea dar de alta: ");
        String nif = s.next();
        int posicion = gestionClientes.devuelvePOSPorNIF(nif);
        if (posicion != -1){
            if (gestionClientes.clientes[posicion].isActivo()){
                vista.muestraMensaje("No se puede dar de alta a un cliente activo\n");
                vista.muestraMensaje("Cliente dado de alta con éxito\n");
            }
            else gestionClientes.altaACliente(posicion);
        } else vista.muestraMensaje("El cliente introducido no existe\n");
        menuGeneral();
    }


    public void registraEquipos(){
        String tipo, marca, modelo, numSerie;
        vista.muestraMensaje("**** Registra Equipos ****\n");
        vista.muestraMensaje("Introduce el nif del cliente activo al que se va a asociar este equipo: ");
        int posicion = gestionClientes.devuelvePOSPorNIF(s.next());
        if (posicion != -1){
            vista.muestraMensaje("Introduce el número de serie del Equipo: ");
            numSerie = s.next();
            if (gestionEquipos.devuelvePosPorNumSerie(numSerie) == -1){
                do {
                    vista.muestraMensaje("Introduce el tipo de equipo (PC/portatil/impresora): ");
                    tipo = s.next().toLowerCase();
                    if (!tipo.equals("pc") && !tipo.equals("portatil") && !tipo.equals("impresora")) vista.muestraMensaje("Por favor, introduzca el tipo correcto\n");
                } while (!tipo.equals("pc") && !tipo.equals("portatil") && !tipo.equals("impresora"));
                vista.muestraMensaje("Introduce la marca del Equipo: ");
                marca = s.next();
                vista.muestraMensaje("Introduce el modelo del Equipo: ");
                modelo = s.nextLine();
                limpiaBuffer();
                gestionEquipos.registraEquipos(new Equipo(numSerie, tipo, marca, modelo));
            } else vista.muestraMensaje("Este equipo ya está registrado\n");
        } else vista.muestraMensaje("El cliente introducido no existe\n");
        menuGeneral();
    }


    public void modificaEquipo(){
        int opcion;
        vista.muestraMensaje("Introduce el número de serie del equipo que desea modificar: ");
        String numSerie = s.next();
        int posicion = gestionEquipos.devuelvePosPorNumSerie(numSerie);
        if (posicion != -1){
            do {
                vista.muestraMensaje(vista.modificaEquipo());
                opcion = s.nextInt();
                switch (opcion){
                    case 1:
                        vista.muestraMensaje("Introduce el tipo de equipo que se trata (PC/portatil/impresora): ");
                        gestionEquipos.equipos[posicion].setTipo(s.next());
                        break;
                    case 2:
                        vista.muestraMensaje("Introduce la nueva marca: ");
                        gestionEquipos.equipos[posicion].setMarca(s.nextLine());
                        limpiaBuffer();
                        break;
                    case 3:
                        vista.muestraMensaje("Introduce el nuevo modelo: ");
                        gestionEquipos.equipos[posicion].setModelo(s.nextLine());
                        limpiaBuffer();
                        break;
                    case 4:
                        vista.muestraMensaje("Saliendo...\n");
                        break;
                    default: {
                        vista.muestraMensaje("Por favor, introduce la opción correspondiente\n");
                        break;
                    }
                }
            } while (opcion != 4);
        } else vista.muestraMensaje("El nif introducido no corresponde a ningún equipo registrado\n");
        menuGeneral();
    }

    private void daBajaEquipo(){
        vista.muestraMensaje("Introduce el numero de serie del equipo que desea dar de baja: ");
        String numSerie = s.next();
        int posicion = gestionEquipos.devuelvePosPorNumSerie(numSerie);
        if (posicion != -1){
            if (gestionEquipos.equipos[posicion].isActivo()) gestionEquipos.bajaAEquipo(posicion);
            else vista.muestraMensaje("No se puede dar de baja a un equipo inactivo\n");
        } else vista.muestraMensaje("El equipo introducido no existe\n");

        menuGeneral();
    }

    private void daAltaEquipo(){
        vista.muestraMensaje("Introduce el numero de serie del equipo que desea dar de alta: ");
        String numSerie = s.next();
        int posicion = gestionEquipos.devuelvePosPorNumSerie(numSerie);
        if (posicion != -1){
            if (gestionEquipos.equipos[posicion].isActivo()) vista.muestraMensaje("No se puede dar de alta a un equipo activo\n");
            else gestionEquipos.altaAEquipo(posicion);
        } else vista.muestraMensaje("El equipo introducido no existe\n");
        menuGeneral();
    }












    // Herramientas ---------------------------------------------------

    public void limpiaBuffer(){
        s.nextLine();
    }

    public static int generaIDs(){
        return (int) (Math.random() * 89999 + 10000);
    }

}
