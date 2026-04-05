package Modelo;

public class Equipo {
    private String numSerie, nifCliente, tipo, marca, modelo;
    private boolean activo;

    public Equipo(String numSerie, String clienteID, String tipo, String marca, String modelo){
        this.numSerie = numSerie;
        this.nifCliente = clienteID;
        this.tipo = tipo;
        this.marca = marca;
        this.modelo = modelo;
        this.activo = true;
    }


    // CRUD de Equipos -----------------------------------------------

    public String getNumSerie() {
        return numSerie;
    }

    public String getNifCliente() {
        return nifCliente;
    }

    public String getTipo() {
        return tipo;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setNumSerie(String numSerie) {
        this.numSerie = numSerie;
    }

    public void setNifCliente(String nifCliente) {
        this.nifCliente = nifCliente;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }


    public String toString() {
        String muestraEquipo = "\n----- Equipo con Número de serie: " + this.getNumSerie() + " -----\n";
        if (isActivo()) muestraEquipo += "- Estado: Activo\n";
        else muestraEquipo += "- Estado: Inactivo\n";
        muestraEquipo += "- Cliente al que pertenece: " + this.getNifCliente() + "\n";
        muestraEquipo += "- Tipo de equipo: " + this.getTipo() + "\n";
        muestraEquipo += "- Marca del equipo: " + this.getMarca() + "\n";
        muestraEquipo += "- Modelo del equipo: " + this.getModelo() + "\n";
        muestraEquipo += "---------------------------------------------\n";
        return muestraEquipo;
    }
}
