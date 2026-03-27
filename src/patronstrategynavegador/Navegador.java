package patronstrategynavegador;

public class Navegador {

    private String nombreAplicacion;
    private String ciudad;
    private String version;
    private String idioma;
    private EstrategiasDeRutas estrategiaActual;

    public Navegador(String nombreAplicacion, String ciudad, String version,
                     String idioma, EstrategiasDeRutas estrategiaActual) {
        this.nombreAplicacion = nombreAplicacion;
        this.ciudad = ciudad;
        this.version = version;
        this.idioma = idioma;
        this.estrategiaActual = estrategiaActual;
    }

    public void setEstrategiaRuta(EstrategiasDeRutas estrategiaActual) {
        this.estrategiaActual = estrategiaActual;
    }

    public void mostrarDatosNavegador() {
        System.out.println("Aplicacion: " + nombreAplicacion);
        System.out.println("Ciudad: " + ciudad);
        System.out.println("Version: " + version);
        System.out.println("Idioma: " + idioma);
    }

    public void construirRuta(String origen, String destino) {
        if (estrategiaActual == null) {
            System.out.println("No hay estrategia seleccionada.");
            return;
        }

        ResultadoRuta ruta = estrategiaActual.construirRuta(origen, destino);
        mostrarRuta(ruta);
    }

    private void mostrarRuta(ResultadoRuta ruta) {
        System.out.println("\n-----------------------------------");
        System.out.println("Origen: " + ruta.getOrigen());
        System.out.println("Destino: " + ruta.getDestino());
        System.out.println("Medio de transporte: " + ruta.getMedioTransporte());
        System.out.println("Distancia: " + ruta.getDistanciaKm() + " km");
        System.out.println("Tiempo estimado: " + ruta.getTiempoMinutos() + " minutos");
        System.out.println("Descripcion: " + ruta.getDescripcion());
        System.out.println("Costo estimado: $" + ruta.getCostoEstimado());
        System.out.println("Trafico: " + ruta.getTrafico());
        System.out.println("Cantidad de paradas: " + ruta.getCantidadParadas());
        System.out.println("-----------------------------------");
    }

    public String getNombreAplicacion() {
        return nombreAplicacion;
    }

    public String getCiudad() {
        return ciudad;
    }

    public String getVersion() {
        return version;
    }

    public String getIdioma() {
        return idioma;
    }

    public EstrategiasDeRutas getEstrategiaActual() {
        return estrategiaActual;
    }
}