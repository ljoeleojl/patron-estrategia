package patronstrategynavegador;

public class ResultadoRuta {

    private String origen;
    private String destino;
    private double distanciaKm;
    private int tiempoMinutos;
    private String medioTransporte;
    private String descripcion;
    private double costoEstimado;
    private String trafico;
    private int cantidadParadas;

    public ResultadoRuta(String origen, String destino, double distanciaKm, int tiempoMinutos,
                         String medioTransporte, String descripcion, double costoEstimado,
                         String trafico, int cantidadParadas) {
        this.origen = origen;
        this.destino = destino;
        this.distanciaKm = distanciaKm;
        this.tiempoMinutos = tiempoMinutos;
        this.medioTransporte = medioTransporte;
        this.descripcion = descripcion;
        this.costoEstimado = costoEstimado;
        this.trafico = trafico;
        this.cantidadParadas = cantidadParadas;
    }

    public String getOrigen() {
        return origen;
    }

    public String getDestino() {
        return destino;
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }

    public int getTiempoMinutos() {
        return tiempoMinutos;
    }

    public String getMedioTransporte() {
        return medioTransporte;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getCostoEstimado() {
        return costoEstimado;
    }

    public String getTrafico() {
        return trafico;
    }

    public int getCantidadParadas() {
        return cantidadParadas;
    }
}