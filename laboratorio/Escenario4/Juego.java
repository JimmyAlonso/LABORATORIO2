package laboratorio.Escenario4;

public class Juego {

    public static void main(String[] args) {

        ListaJugadores<String> jugadores = new ListaJugadores<>();

        jugadores.add("Jugador 1");
        jugadores.add("Jugador 2");
        jugadores.add("Jugador 3");
        jugadores.add("Jugador 4");

        jugadores.mostrar();

        jugadores.mostrarActual();

        jugadores.siguiente();
        jugadores.siguiente();

        jugadores.anterior();

        jugadores.eliminar("Jugador 3");

        jugadores.mostrar();
    }
}