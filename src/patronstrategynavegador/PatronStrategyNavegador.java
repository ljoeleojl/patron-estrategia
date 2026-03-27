package patronstrategynavegador;

public class PatronStrategyNavegador {

    public static void main(String[] args) {

        System.out.println("SIMULACION DEL PATRON STRATEGY");
        System.out.println();

        Navegador navegador = new Navegador(
                "CityRoute",
                "Bogota",
                "1.0",
                "Espanol",
                new RutaEnCarro()
        );

        navegador.mostrarDatosNavegador();

        navegador.construirRuta("Universidad Distrital", "Aeropuerto El Dorado");

        navegador.setEstrategiaRuta(new RutaAPie());
        navegador.construirRuta("Museo del Oro", "Plaza de Bolivar");

        navegador.setEstrategiaRuta(new RutaTransportePublico());
        navegador.construirRuta("Portal Norte", "Terminal de Transporte");
    }
}