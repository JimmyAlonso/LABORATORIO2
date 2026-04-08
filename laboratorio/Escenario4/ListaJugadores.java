package laboratorio.Escenario4;

public class ListaJugadores<T> {

    private Node<T> first;
    private Node<T> last;
    private Node<T> actual;
    private int size;

    public ListaJugadores() {
        first = null;
        last = null;
        actual = null;
        size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    // Agregar jugador
    public void add(T data) {
        Node<T> nuevo = new Node<>(data);

        if (isEmpty()) {
            first = nuevo;
            last = nuevo;
            nuevo.setNext(nuevo);
            nuevo.setPrev(nuevo);
            actual = nuevo;
        } else {
            nuevo.setPrev(last);
            nuevo.setNext(first);

            last.setNext(nuevo);
            first.setPrev(nuevo);

            last = nuevo;
        }
        size++;
    }

    // Siguiente turno
    public void siguiente() {
        if (actual != null) {
            actual = actual.getNext();
            System.out.println("Turno de: " + actual.getData());
        }
    }

    // Turno anterior
    public void anterior() {
        if (actual != null) {
            actual = actual.getPrev();
            System.out.println("Turno de: " + actual.getData());
        }
    }

    // Mostrar actual
    public void mostrarActual() {
        if (actual != null) {
            System.out.println("Jugador actual: " + actual.getData());
        }
    }

    // Mostrar todos
    public void mostrar() {
        if (isEmpty()) {
            System.out.println("No hay jugadores");
            return;
        }

        Node<T> aux = first;
        System.out.println("Jugadores:");

        do {
            System.out.println(aux.getData());
            aux = aux.getNext();
        } while (aux != first);

        System.out.println();
    }

    // Eliminar jugador
    public void eliminar(T dato) {
        if (isEmpty()) return;

        Node<T> aux = first;

        do {
            if (aux.getData().equals(dato)) {

                if (first == last) {
                    first = null;
                    last = null;
                    actual = null;
                } else {
                    aux.getPrev().setNext(aux.getNext());
                    aux.getNext().setPrev(aux.getPrev());

                    if (aux == first) {
                        first = aux.getNext();
                    }

                    if (aux == last) {
                        last = aux.getPrev();
                    }

                    if (aux == actual) {
                        actual = aux.getNext();
                    }
                }

                size--;
                return;
            }

            aux = aux.getNext();

        } while (aux != first);
    }
}