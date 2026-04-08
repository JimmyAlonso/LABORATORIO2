package laboratorio.Escenario3;

public class Musica {

    public static void main(String[] args) {

        ListaCircular<String> lista = new ListaCircular<>();

        lista.add("Cancion 1");
        lista.add("Cancion 2");
        lista.add("Cancion 3");
        lista.add("Cancion 4");

        lista.mostrar();

        lista.mostrarActual();

        lista.siguiente();
        lista.siguiente();
        lista.siguiente();
        lista.siguiente(); // vuelve al inicio automático

        lista.eliminar("Cancion 2");

        lista.mostrar();
    }
}