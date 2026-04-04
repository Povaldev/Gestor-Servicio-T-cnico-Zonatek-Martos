package Controlador;

import Modelo.*;
import Vista.Vista;

import java.util.Scanner;

public class Controlador {
    Scanner s = new Scanner(System.in);
    private final Vista vista = new Vista();
    private final GestionClientes gestionClientes = new GestionClientes(100);
    private final GestionEquipos gestionEquipos = new GestionEquipos(100);
    private final GestionReparaciones gestionReparaciones = new GestionReparaciones(100);
    private final GestionRepuestos gestionRepuestos = new GestionRepuestos(100);


    public void menuGeneral(){
        int opcion;
        do {
            vista.muestraMensaje(vista.menuGeneral());
            opcion = s.nextInt();
            switch (opcion) {
                case 1 -> menuCliente();
                case 2 -> menuEquipo();
                case 3 -> menuReparacion();
                case 4 -> vista.muestraMensaje("Saliendo...\n");
                default -> vista.muestraMensaje("Por favor, introduzca la opción correspondiente\n");
            }
        } while (opcion != 4);
    }

    public void menuCliente(){
        vista.muestraMensaje(vista.menuCliente());
        switch (s.nextInt()){
            case 1 -> daAltaCliente();
            case 2 -> modificaCliente();
            case 3 -> daBajaCliente();
            case 4 -> listarClientes();
            case 5 -> menuGeneral();
            default -> vista.muestraMensaje("Por favor, introduce la opción correspondiente\n");
        }
    }

    public void daAltaCliente(){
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

//    private void daAltaCliente(){
//        vista.muestraMensaje("Introduce nif del cliente que desea dar de alta: ");
//        String nif = s.next();
//        int posicion = gestionClientes.devuelvePOSPorNIF(nif);
//        if (posicion != -1){
//            if (gestionClientes.clientes[posicion].isActivo()){
//                vista.muestraMensaje("No se puede dar de alta a un cliente activo\n");
//                vista.muestraMensaje("Cliente dado de alta con éxito\n");
//            }
//            else gestionClientes.altaACliente(posicion);
//        } else vista.muestraMensaje("El cliente introducido no existe\n");
//        menuGeneral();
//    }

    public void listarClientes(){

    }

    public void menuEquipo(){
        vista.muestraMensaje(vista.menuEquipo());
        switch (s.nextInt()){
            case 1 -> daAltaEquipo();
            case 2 -> listarEquipos();
            case 3 -> modificaEquipo();
            case 4 -> daBajaEquipo();
            case 5 -> menuGeneral();
            default -> vista.muestraMensaje("Por favor, introduce la opción correspondiente\n");
        }
    }

    public void daAltaEquipo(){
        String tipo, marca, modelo, numSerie;
        vista.muestraMensaje("**** Registra Equipos ****\n");
        vista.muestraMensaje("Introduce el nif del cliente activo al que se va a asociar este equipo: ");
        int posicion = gestionClientes.devuelvePOSPorNIF(s.next());
        if (posicion != -1){
            if (gestionClientes.clientes[posicion].isActivo()){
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
            } else vista.muestraMensaje("El cliente introducido está inactivo\n");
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
        } else vista.muestraMensaje("El número de serie introducido no existe\n");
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

//    private void daAltaEquipo(){
//        limpiaBuffer();
//        vista.muestraMensaje("Introduce el numero de serie del equipo que desea dar de alta: ");
//        String numSerie = s.next();
//        int posicion = gestionEquipos.devuelvePosPorNumSerie(numSerie);
//        if (posicion != -1){
//            if (gestionEquipos.equipos[posicion].isActivo()) vista.muestraMensaje("No se puede dar de alta a un equipo activo\n");
//            else gestionEquipos.altaAEquipo(posicion);
//        } else vista.muestraMensaje("El equipo introducido no existe\n");
//        menuGeneral();
//    }

    public void listarEquipos(){

    }

    public void menuReparacion(){
        vista.muestraMensaje(vista.menuReparacion());
        switch (s.nextInt()){
            case 1 -> nuevaReparacion();
            case 2 -> estadoReparacion();
            case 3 -> stockRepuestos();
            case 4 -> listarReparaciones();
            case 5 -> menuGeneral();
            default -> vista.muestraMensaje("Por favor, introduce la opción correspondiente\n");
        }
    }

    public void nuevaReparacion(){
        limpiaBuffer();
        vista.muestraMensaje("Introduce el equipo activo (número de serie) que desea reparar: ");
        String numSerie = s.nextLine();
        if (gestionEquipos.devuelvePosPorNumSerie(numSerie) != -1){
            vista.muestraMensaje("Introduce el diagnóstico inicial del equipo: ");
            String diagnosticoInicial = s.nextLine();
            vista.muestraMensaje("Introduce el coste de mano de obra inicial:");
            int costeManoObra = s.nextInt();
            if (!analizaDato(costeManoObra, int.class)) vista.muestraMensaje(vista.datoErroneo());
            else {
                limpiaBuffer();
                vista.muestraMensaje("Estableciendo estado de reparación a recibido...\n");
                gestionReparaciones.nuevaReparacion(new Reparacion(numSerie, diagnosticoInicial, costeManoObra));
                vista.muestraMensaje("Se ha registrado la reparación con éxito 👍\n");
            }
        } else vista.muestraMensaje("El equipo introducido no existe\n");
        menuGeneral();
    }

    public void estadoReparacion(){
        vista.muestraMensaje("Introduce el id de la reparación para gestionar su estado: ");
        String idReparacion = s.nextLine();
        int posicion = gestionReparaciones.devuelvePosPorID(idReparacion);
        if (posicion != -1){
            vista.muestraMensaje("El estado de esta reparacion es " + gestionReparaciones.reparaciones[posicion].getEstadoReparacion() + "\n");
        } else vista.muestraMensaje("La reparación introducida no existe\n");

    }

    public void stockRepuestos(){

    }

    public void listarReparaciones(){

    }



    public void pideRepuesto(){

    }







    // Herramientas ---------------------------------------------------

    public void limpiaBuffer(){
        s.nextLine();
    }

    public boolean analizaDato(Object dato, Object datoDeseado){
        return dato == datoDeseado;
    }

    public static int generaIDs(){
        return (int) (Math.random() * 89999 + 10000);
    }
}
