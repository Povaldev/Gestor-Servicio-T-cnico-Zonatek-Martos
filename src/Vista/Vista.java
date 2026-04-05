package Vista;

public class Vista {


    public String menuGeneral(){
        String muestra = "\n******* MENU GENERAL *******\n";
        muestra += "1. Menu Clientes\n";
        muestra += "2. Menu Equipos\n";
        muestra += "3. Menu Reparaciones\n";
        muestra += "4. Salir\n";
        return muestra;
    }
    public String menuCliente(){
        String muestra = "\n******* MENU CLIENTES *******\n";
        muestra += "1. Dar de alta a un cliente\n";
        muestra += "2. Modificar cliente\n";
        muestra += "3. Dar de baja a un cliente\n";
        muestra += "4. Listar todos los clientes\n";
        muestra += "5. Salir\n";
        return muestra;
    }

    public String modificaCliente(){
        String muestra = "\n**** Menu modifica Cliente ****\n";
        muestra += "-- Indique los campos que desea modificar --\n";
        muestra += "-- 1. NIF\n";
        muestra += "-- 2. Nombre completo\n";
        muestra += "-- 3. Teléfono\n";
        muestra += "-- 4. Email\n";
        muestra += "-- 5. Tipo de cliente\n";
        muestra += "-- 6. Salir\n";
        return muestra;
    }

    public String menuEquipo(){
        String muestra = "\n******* MENU EQUIPOS *******\n";
        muestra += "1. Dar de alta a un equipo\n";
        muestra += "2. Listar equipos\n";
        muestra += "3. Modificar equipo\n";
        muestra += "4. Dar de baja un equipo\n";
        muestra += "5. Salir\n";
        return muestra;
    }

    public String modificaEquipo(){
        String muestra = "\n**** Menu modifica Equipo ****\n";
        muestra += "-- Indique los campos que desea modificar --\n";
        muestra += "-- 1. Tipo\n";
        muestra += "-- 2. Marca\n";
        muestra += "-- 3. Modelo\n";
        muestra += "-- 4. Salir\n";
        return muestra;
    }

    public String menuListarEquipos(){
        String muestra = "\n**** Menu listado equipos ****\n";
        muestra += "1. Mostrar todos los equipos\n";
        muestra += "2. Filtrar equipos por cliente\n";
        muestra += "3. Salir\n";
        return muestra;
    }

    public String menuReparacion(){
        String muestra = "\n******* MENU REPARACIONES *******\n";
        muestra += "1. Nueva reparación\n";
        muestra += "2. Estado reparación\n";
        muestra += "3. Repuestos disponibles\n";
        muestra += "4. Mostar reparaciones\n";
        muestra += "5. Salir\n";
        return muestra;
    }

    public String menuListarReparacion(){
        String muestra = "\n**** Menu listado reparaciones ****\n";
        muestra += "1. Mostrar todas las reparaciones\n";
        muestra += "2. Filtrar reparaciones por cliente\n";
        muestra += "3. Filtrar reparaciones por estado\n";
        muestra += "4. Salir\n";
        return muestra;
    }

    public String clienteInexistente(){
        return "El cliente introducido no existe ❌\n";
    }

    public String equipoInexistente(){
        return "El equipo introducido no existe ❌\n";
    }

    public String reparacionInexistente(){
        return "La reparación introducida no existe ❌\n";
    }


    public String datoErroneo(){
        return "El tipo de dato introducido es erroneo ❌\n";
    }

    public String opcionIncorrecta(){
        return "Por favor, introduce la opción correspondiente\n";
    }

    public void muestraMensaje(String mensaje){
        System.out.print(mensaje);
    }
}
