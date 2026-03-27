package patronstrategynavegador;

public class RutaEnCarro implements EstrategiasDeRutas {

    private double velocidadPromedio;
    private boolean usaPeajes;
    private boolean evitaTrafico;
    private String tipoVia;

    public RutaEnCarro() {
        this.velocidadPromedio = 45.0;
        this.usaPeajes = false;
        this.evitaTrafico = true;
        this.tipoVia = "Avenidas principales";
    }

    @Override
    public ResultadoRuta construirRuta(String origen, String destino) {
        String descripcion = "Ruta en carro usando " + tipoVia
                + ", evitando zonas con trafico pesado.";

        return new ResultadoRuta(
                origen,
                destino,
                12.0,
                20,
                "Carro",
                descripcion,
                15000.0,
                "Medio",
                0
        );
    }

    public double getVelocidadPromedio() {
        return velocidadPromedio;
    }

    public boolean isUsaPeajes() {
        return usaPeajes;
    }

    public boolean isEvitaTrafico() {
        return evitaTrafico;
    }

    public String getTipoVia() {
        return tipoVia;
    }
}