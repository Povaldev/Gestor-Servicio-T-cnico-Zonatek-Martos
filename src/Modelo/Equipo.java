package Modelo;

import Controlador.Controlador;

public class Equipo {
    private String numSerie, tipo, marca, modelo;
    private boolean activo;

    public Equipo(String numSerie, String tipo, String marca, String modelo){
        this.numSerie = numSerie;
        this.tipo = tipo;
        this.marca = marca;
        this.modelo = modelo;
    }


    // CRUD de Equipos -----------------------------------------------

    public String getNumSerie() {
        return numSerie;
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

    @Override
    public String toString() {
        return super.toString();
    }
}
