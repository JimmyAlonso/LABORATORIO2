package laboratorio.Escenario2;

public class Navegador {

    public static void main(String[] args) {

        Historial<String> nav = new Historial<>();

        nav.visitar("google.com");
        nav.visitar("youtube.com");
        nav.visitar("facebook.com");

        nav.mostrarActual();

        nav.atras();
        nav.atras();

        nav.adelante();

        nav.visitar("twitter.com"); 

        nav.adelante(); 

        nav.mostrarActual();
    }
}