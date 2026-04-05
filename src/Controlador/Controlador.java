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


    public void cargarDatos(){
        gestionClientes.cargarClientes();
        gestionEquipos.cargarEquipos();
        gestionReparaciones.cargarReparaciones();
        gestionRepuestos.cargarRepuestos();
        menuGeneral();
    }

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
                default -> vista.muestraMensaje(vista.opcionIncorrecta());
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
            default -> vista.muestraMensaje(vista.opcionIncorrecta());
        }
    }

    public void daAltaCliente(){
        limpiaBuffer();
        int posicion;
        String nif, telefono, email, tipo;
        vista.muestraMensaje("\n**** Dar de alta un cliente ****\n");
        vista.muestraMensaje("Introduce el nombre completo: ");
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
                if (!tipo.equals("particular") && !tipo.equals("empresa")) vista.muestraMensaje(vista.datoErroneo());
            } while (!tipo.equals("particular") && !tipo.equals("empresa"));
            gestionClientes.altaACliente(new Cliente(nombreCompleto, nif, telefono, email, tipo));
            gestionClientes.guardarClientes();
            vista.muestraMensaje("Cliente registrado ✅\n");
            menuCliente();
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
                        gestionClientes.guardarClientes();
                        break;
                    case 2:
                        vista.muestraMensaje("Introduce el nuevo nombre completo: ");
                        gestionClientes.clientes[posicion].setNombre(s.nextLine());
                        gestionClientes.guardarClientes();
                        limpiaBuffer();
                        break;
                    case 3:
                        vista.muestraMensaje("Introduce el nuevo teléfono: ");
                        gestionClientes.clientes[posicion].setTelefono(s.next());
                        gestionClientes.guardarClientes();
                        break;
                    case 4:
                        vista.muestraMensaje("Introduce el nuevo email: ");
                        gestionClientes.clientes[posicion].setEmail(s.next());
                        gestionClientes.guardarClientes();
                        break;
                    case 5:
                        vista.muestraMensaje("Introduce el tipo de cliente del que se trata (particular/empresa): ");
                        String tipo = s.next().toLowerCase();
                        if (tipo.equals("particular") || tipo.equals("empresa")){
                            gestionClientes.clientes[posicion].setTipo(tipo);
                            gestionClientes.guardarClientes();
                        } else vista.muestraMensaje(vista.datoErroneo());
                        break;
                    case 6:
                        vista.muestraMensaje("Saliendo al menu de clientes...\n");
                        break;
                }
            } while (opcion != 6);
        } else vista.muestraMensaje("El nif introducido no corresponde a ningún cliente registrado\n");
        menuCliente();
    }

    private void daBajaCliente(){
        vista.muestraMensaje("Introduce nif del cliente que desea dar de baja: ");
        String nif = s.next();
        int posicion = gestionClientes.devuelvePOSPorNIF(nif);
        if (posicion != -1){
            if (gestionClientes.clientes[posicion].isActivo()){
                gestionClientes.bajaACliente(posicion);
                gestionClientes.guardarClientes();
                vista.muestraMensaje("Cliente dado de baja con éxito ✅\n");
            }
            else vista.muestraMensaje("No se puede dar de baja a un cliente inactivo\n");
        } else vista.muestraMensaje(vista.clienteInexistente());

        menuCliente();
    }

    public void listarClientes(){
        vista.muestraMensaje(gestionClientes.listarClientes());
        menuCliente();
    }

    public void menuEquipo(){
        vista.muestraMensaje(vista.menuEquipo());
        switch (s.nextInt()){
            case 1 -> daAltaEquipo();
            case 2 -> menuListarEquipos();
            case 3 -> modificaEquipo();
            case 4 -> daBajaEquipo();
            case 5 -> menuGeneral();
            default -> vista.muestraMensaje(vista.opcionIncorrecta());
        }
    }

    public void daAltaEquipo(){
        String tipo, marca, modelo, numSerie;
        vista.muestraMensaje("**** Dar de alta un equipo ****\n");
        vista.muestraMensaje("Introduce el nif del cliente activo al que se va a asociar este equipo: ");
        String nif = s.next();
        int posicion = gestionClientes.devuelvePOSPorNIF(nif);
        if (posicion != -1){
            if (gestionClientes.clientes[posicion].isActivo()){
                vista.muestraMensaje("Introduce el número de serie del Equipo: ");
                numSerie = s.next();
                if (gestionEquipos.devuelvePosPorNumSerie(numSerie) == -1){
                    do {
                        vista.muestraMensaje("Introduce el tipo de equipo (PC/portatil/impresora): ");
                        tipo = s.next().toLowerCase();
                        if (!tipo.equals("pc") && !tipo.equals("portatil") && !tipo.equals("impresora")) vista.muestraMensaje(vista.datoErroneo());
                    } while (!tipo.equals("pc") && !tipo.equals("portatil") && !tipo.equals("impresora"));
                    vista.muestraMensaje("Introduce la marca del Equipo: ");
                    marca = s.next();
                    vista.muestraMensaje("Introduce el modelo del Equipo: ");
                    modelo = s.nextLine();
                    limpiaBuffer();
                    gestionEquipos.altaAEquipo(new Equipo(numSerie, nif, tipo, marca, modelo));
                    gestionEquipos.guardarEquipos();
                    vista.muestraMensaje("Se ha dado de alta correctamente el equipo ✅");
                } else vista.muestraMensaje("Este equipo ya está registrado\n");
            } else vista.muestraMensaje("El cliente introducido está inactivo\n");
        } else vista.muestraMensaje(vista.clienteInexistente());
        menuEquipo();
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
                        gestionEquipos.guardarEquipos();
                        break;
                    case 2:
                        vista.muestraMensaje("Introduce la nueva marca: ");
                        gestionEquipos.equipos[posicion].setMarca(s.nextLine());
                        gestionEquipos.guardarEquipos();
                        limpiaBuffer();
                        break;
                    case 3:
                        vista.muestraMensaje("Introduce el nuevo modelo: ");
                        gestionEquipos.equipos[posicion].setModelo(s.nextLine());
                        gestionEquipos.guardarEquipos();
                        limpiaBuffer();
                        break;
                    case 4:
                        vista.muestraMensaje("Saliendo...\n");
                        break;
                    default: {
                        vista.muestraMensaje(vista.opcionIncorrecta());
                        break;
                    }
                }
            } while (opcion != 4);
        } else vista.muestraMensaje(vista.equipoInexistente());
        menuEquipo();
    }

    private void daBajaEquipo(){
        vista.muestraMensaje("Introduce el numero de serie del equipo que desea dar de baja: ");
        String numSerie = s.next();
        int posicion = gestionEquipos.devuelvePosPorNumSerie(numSerie);
        if (posicion != -1){
            if (gestionEquipos.equipos[posicion].isActivo()){
                gestionEquipos.bajaAEquipo(posicion);
                gestionEquipos.guardarEquipos();
                vista.muestraMensaje("Equipo dado de baja con éxito ✅");
            }
            else vista.muestraMensaje("No se puede dar de baja a un equipo inactivo\n");
        } else vista.muestraMensaje(vista.equipoInexistente());

        menuEquipo();
    }

    public void menuListarEquipos(){
        vista.muestraMensaje(vista.menuListarEquipos());
        switch (s.nextInt()){
            case 1 -> listarEquipos();
            case 2 -> listarEquiposPorCliente();
            case 3 -> menuEquipo();
        }
    }

    public void listarEquipos(){
        limpiaBuffer();
        vista.muestraMensaje(gestionEquipos.listarEquipos());
        menuEquipo();
    }

    public void listarEquiposPorCliente(){
        limpiaBuffer();
        vista.muestraMensaje("Introduce el ID del cliente para filtrar: ");
        vista.muestraMensaje(gestionEquipos.listarEquiposPorCliente(s.nextLine()));
        menuEquipo();
    }

    public void menuReparacion(){
        vista.muestraMensaje(vista.menuReparacion());
        switch (s.nextInt()){
            case 1 -> nuevaReparacion();
            case 2 -> estadoReparacion();
            case 3 -> anadeRepuestos();
            case 4 -> menuListarReparacion();
            case 5 -> menuGeneral();
            default -> vista.muestraMensaje(vista.opcionIncorrecta());
        }
    }

    public void nuevaReparacion(){
        limpiaBuffer();
        vista.muestraMensaje("Introduce el equipo activo (número de serie) que desea reparar: ");
        String numSerie = s.nextLine();
        int posEquipo = gestionEquipos.devuelvePosPorNumSerie(numSerie);
        if (posEquipo != -1){
            if (gestionEquipos.equipos[posEquipo].isActivo()){
                vista.muestraMensaje("Introduce el diagnóstico inicial del equipo: ");
                String diagnosticoInicial = s.nextLine();
                vista.muestraMensaje("Introduce el coste de mano de obra inicial: ");
                int costeManoObra = s.nextInt();
                limpiaBuffer();
                vista.muestraMensaje("Estableciendo estado de reparación a 'recibido'...\n");
                gestionReparaciones.nuevaReparacion(new Reparacion(numSerie, diagnosticoInicial, costeManoObra));
                gestionReparaciones.guardarReparaciones();
                vista.muestraMensaje("Se ha registrado la reparación con éxito ✅\n");
                vista.muestraMensaje("ID de reparación: " + gestionReparaciones.reparaciones[(gestionReparaciones.cantidadReparaciones)-1].getIdReparacion() + "\n");
            } else vista.muestraMensaje("No se puede crear una reparación de un equipo inactivo");
        } else vista.muestraMensaje(vista.equipoInexistente());
        menuReparacion();
    }

    public void estadoReparacion(){
        limpiaBuffer();
        vista.muestraMensaje("Introduce el id de la reparación para gestionar su estado: ");
        String idReparacion = s.nextLine();
        int posicion = gestionReparaciones.devuelvePosPorID(idReparacion);
        if (posicion != -1){
            Reparacion r = gestionReparaciones.reparaciones[posicion];
            int posicionEstado = r.getEstadoReparacion().ordinal();
            EstadoReparacion siguienteEstadoReparacion = EstadoReparacion.values()[posicionEstado+1];
            vista.muestraMensaje("El estado de esta reparacion es " + r.getEstadoReparacion() + "\n");
            vista.muestraMensaje("¿Avanzar al siguiente estado de reparación? (" + siguienteEstadoReparacion +") (s/n)\n");
            if (s.nextLine().equals("s")){
                r.setEstadoReparacion(siguienteEstadoReparacion);
                vista.muestraMensaje("Estado de reparación avanzado a " + siguienteEstadoReparacion + " con éxito ✅");
            }
        } else vista.muestraMensaje(vista.reparacionInexistente());
        menuReparacion();
    }

    public void anadeRepuestos(){
        limpiaBuffer();
        int cantidad, precio;
        vista.muestraMensaje("Introduce el ID de la reparación a la que desea añadir un repuesto: ");
        String idReparacion = s.nextLine();
        int posicion = gestionReparaciones.devuelvePosPorID(idReparacion);
        if (posicion != -1){
            vista.muestraMensaje("Indica la descripción del repuesto: ");
            String descripcion = s.nextLine();
            vista.muestraMensaje("Introduce la cantidad de este repuesto: ");
            cantidad = s.nextInt();
            vista.muestraMensaje("Introduce el precio de este repuesto: ");
            precio = s.nextInt();
            gestionReparaciones.reparaciones[posicion].anadeRepuesto(new Repuesto(idReparacion, descripcion, cantidad, precio));
            gestionRepuestos.anadeRepuesto(new Repuesto(idReparacion, descripcion, cantidad, precio));
            gestionRepuestos.guardarRepuestos();
            vista.muestraMensaje("Se ha añadido el repuesto con éxito ✅");
        } else vista.muestraMensaje(vista.reparacionInexistente());
        menuReparacion();
    }

    public void menuListarReparacion(){
        vista.muestraMensaje(vista.menuListarReparacion());
        switch (s.nextInt()){
            case 1 -> listarReparaciones();
            case 2 -> listarReparacionesPorCliente();
            case 3 -> listarReparacionesPorEstado();
            case 4 -> menuReparacion();
            default -> vista.muestraMensaje(vista.opcionIncorrecta());
        }
    }

    public void listarReparaciones(){
        limpiaBuffer();
        vista.muestraMensaje(gestionReparaciones.listarReparaciones());
        menuReparacion();
    }

    /// listarReparacionesPorCliente
    /// Función que muestra las reparaciones filtrada por cliente.
    /// Se le pregunta al usuario el NIF del cliente y se buscan los equipos asociados
    /// a este cliente dentro del array general de equipos. Posteriormente se buscan
    /// todas las reparaciones de los equipos asociados en el array general de reparaciones,
    /// utilizando identificadores únicos por cada modelo. A continuación, se extraen los IDs
    /// de las reparaciones que coinciden con el criterio de búsqueda desde el array general
    /// de reparaciones en gestionReparaciones y se asignan a un array de String auxiliar.
    /// Por último se llama a la función 'listarReparacionesPorCliente()' de 'gestionCliente'
    /// pasandole el NIF del cliente y el array de IDs auxiliar creado devolviendo un String
    /// con la lista completa de las reparaciones filtradas que se muestran llamando a la función
    /// 'muestraMensaje' en 'Vista'.

    public void listarReparacionesPorCliente(){
        limpiaBuffer();
        String[] IDsReparacionesAux = new String[100];
        int cantIDsReparacionesAux = 0;
        vista.muestraMensaje("Introduce el nif del cliente correspondiente: ");
        String nifCliente = s.nextLine();
        if (gestionClientes.devuelvePOSPorNIF(nifCliente) != -1){
            for (int i = 0; i < gestionEquipos.getCantEquipos(); i++) {
                if (gestionEquipos.equipos[i].getNifCliente().equals(nifCliente)){
                    for (int j = 0; j < gestionReparaciones.getCantidadReparaciones(); j++) {
                        if (gestionEquipos.equipos[i].getNumSerie().equals(gestionReparaciones.reparaciones[j].getNumSerieEquipo())) IDsReparacionesAux[cantIDsReparacionesAux++] = gestionReparaciones.reparaciones[j].getIdReparacion();
                    }
                }
            }
            vista.muestraMensaje(gestionReparaciones.listarReparacionesPorCliente(nifCliente, IDsReparacionesAux, cantIDsReparacionesAux));
        } else vista.muestraMensaje(vista.clienteInexistente());

    }

    public void listarReparacionesPorEstado(){
        limpiaBuffer();
        vista.muestraMensaje("Introduce el estado de reparación:");
        EstadoReparacion estadoReparacion = EstadoReparacion.valueOf(s.nextLine().toUpperCase());
        vista.muestraMensaje(gestionReparaciones.listarReparacionesPorEstado(estadoReparacion));
    }

    public void pideRepuesto(){

    }







    // Herramientas ---------------------------------------------------

    public void limpiaBuffer(){
        s.nextLine();
    }

    public static int generaIDs(){
        return (int) (Math.random() * 89999 + 10000);
    }
}
