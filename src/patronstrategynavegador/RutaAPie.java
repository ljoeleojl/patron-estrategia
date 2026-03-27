package patronstrategynavegador;

public class RutaAPie implements EstrategiasDeRutas {

    private double velocidadPromedio;
    private boolean usaCallesPeatonales;
    private String nivelDificultad;
    private boolean seguraDeNoche;

    public RutaAPie() {
        this.velocidadPromedio = 5.0;
        this.usaCallesPeatonales = true;
        this.nivelDificultad = "Baja";
        this.seguraDeNoche = true;
    }

    @Override
    public ResultadoRuta construirRuta(String origen, String destino) {
        String descripcion = "Ruta a pie por calles peatonales y atajos caminables."
                + " Nivel de dificultad: " + nivelDificultad + ".";

        return new ResultadoRuta(
                origen,
                destino,
                3.0,
                35,
                "A pie",
                descripcion,
                0.0,
                "Bajo",
                0
        );
    }

    public double getVelocidadPromedio() {
        return velocidadPromedio;
    }

    public boolean isUsaCallesPeatonales() {
        return usaCallesPeatonales;
    }

    public String getNivelDificultad() {
        return nivelDificultad;
    }

    public boolean isSeguraDeNoche() {
        return seguraDeNoche;
    }
}