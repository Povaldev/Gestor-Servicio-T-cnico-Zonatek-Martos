package Modelo;

public class Reparacion {

    private String idReparacion;
    private String numSerieEquipo;
    private String diagnostico;
    private int costeManoObra;
    private EstadoReparacion estadoReparacion;
    private Repuesto[] repuestos;

    public Reparacion(String numSerieEquipo, String diagnostico, int costeManoObra){
        this.idReparacion = String.valueOf(Controlador.Controlador.generaIDs());
        this.numSerieEquipo = numSerieEquipo;
        this.diagnostico = diagnostico;
        this.costeManoObra = costeManoObra;
        this.estadoReparacion = EstadoReparacion.RECIBIDO;
        this.repuestos = new Repuesto[100];
    }

    public String getIdReparacion() {
        return idReparacion;
    }

    public String getNumSerieEquipo() {
        return numSerieEquipo;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public int getCosteManoObra() {
        return costeManoObra;
    }

    public EstadoReparacion getEstadoReparacion() {
        return estadoReparacion;
    }

    public void setNumSerieEquipo(String numSerieEquipo) {
        this.numSerieEquipo = numSerieEquipo;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public void setCosteManoObra(int costeManoObra) {
        this.costeManoObra = costeManoObra;
    }

    public void setEstadoReparacion(EstadoReparacion estadoReparacion) {
        this.estadoReparacion = estadoReparacion;
    }
}
