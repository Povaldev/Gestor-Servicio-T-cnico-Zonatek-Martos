package Vista;

public class Vista {

    public String menuGeneral(){
        String muestra = "******* MENU GENERAL *******\n";
        muestra += "1. Registrar cliente\n";
        muestra += "2. Modificar cliente\n";
        muestra += "3. Dar de baja a un cliente\n";
        muestra += "4. Dar de alta a un cliente\n";
        muestra += "5. Registrar un equipo\n";
        muestra += "6. Modificar un equipo\n";
        muestra += "7. Dar de baja a un equipo\n";
        muestra += "8. Dar de alta a un equipo\n";
        muestra += "\n";

        return muestra;
    }

    public String modificaCliente(){
        String muestra = "**** Menu modifica Cliente ****\n";
        muestra += "-- Indique los campos que desea modificar --\n";
        muestra += "-- 1. NIF\n";
        muestra += "-- 2. Nombre completo\n";
        muestra += "-- 3. Teléfono\n";
        muestra += "-- 4. Email\n";
        muestra += "-- 5. Tipo de cliente\n";
        muestra += "-- 6. Salir\n";
        return muestra;
    }

    public String modificaEquipo(){
        String muestra = "**** Menu modifica Equipo ****\n";
        muestra += "-- Indique los campos que desea modificar --\n";
        muestra += "-- 1. Tipo\n";
        muestra += "-- 2. Marca\n";
        muestra += "-- 3. Modelo\n";
        muestra += "-- 4. Salir\n";
        return muestra;
    }













    public void muestraMensaje(String mensaje){
        System.out.print(mensaje);
    }
}
