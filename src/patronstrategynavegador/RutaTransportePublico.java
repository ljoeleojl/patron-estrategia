package patronstrategynavegador;

public class RutaTransportePublico implements EstrategiasDeRutas {

    private int numeroTransbordos;
    private boolean usaEstaciones;
    private double costoPasaje;
    private int tiempoEspera;

    public RutaTransportePublico() {
        this.numeroTransbordos = 1;
        this.usaEstaciones = true;
        this.costoPasaje = 3200.0;
        this.tiempoEspera = 8;
    }

    @Override
    public ResultadoRuta construirRuta(String origen, String destino) {
        String descripcion = "Ruta en transporte publico usando estaciones."
                + " Incluye " + numeroTransbordos + " transbordo(s).";

        return new ResultadoRuta(
                origen,
                destino,
                9.0,
                28,
                "Transporte publico",
                descripcion,
                costoPasaje,
                "Medio",
                4
        );
    }

    public int getNumeroTransbordos() {
        return numeroTransbordos;
    }

    public boolean isUsaEstaciones() {
        return usaEstaciones;
    }

    public double getCostoPasaje() {
        return costoPasaje;
    }

    public int getTiempoEspera() {
        return tiempoEspera;
    }
}