package Modelo;

public class Cliente {
    private int ID;
    private String nombre, NIF, telefono, email, tipo;
    private boolean activo;

    public Cliente(String nombre, String NIF, String telefono, String email, String tipo){
        this.nombre = nombre;
        this.NIF = NIF;
        this.telefono = telefono;
        this.email = email;
        this.tipo = tipo;
        this.activo = true;
    }

    public int getID() {
        return ID;
    }

    public String getTipo() {
        return tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getNIF() {
        return NIF;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getEmail() {
        return email;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setNIF(String NIF) {
        this.NIF = NIF;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }


    public String toString() {
        String muestra = "\n----- Cliente con NIF " + this.getID() + "-----\n";
                if (isActivo()) muestra += "Estado: Activo";
                else muestra += "Estado: Inactivo";
                muestra += "-Nombre: " + this.getNombre() + "\n";
                muestra += "-Teléfono: " + this.getTelefono() + "\n";
                muestra += "-Tipo: " + this.getTipo() + "\n";
                return muestra;
    }
}
