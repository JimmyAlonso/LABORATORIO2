package laboratorio.Escenario3;

public class ListaCircular<T> {

    private Node<T> firstNode;
    private Node<T> lastNode;
    private Node<T> actual;
    private int size;

    public ListaCircular() {
        firstNode = null;
        lastNode = null;
        actual = null;
        size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    // Agregar canción
    public void add(T data) {
        Node<T> newNode = new Node<>(data);

        if (isEmpty()) {
            firstNode = newNode;
            lastNode = newNode;
            newNode.setNextNode(newNode); // se apunta a sí mismo
            actual = newNode;
        } else {
            lastNode.setNextNode(newNode);
            newNode.setNextNode(firstNode);
            lastNode = newNode;
        }
        size++;
    }

    // Avanzar canción
    public void siguiente() {
        if (actual != null) {
            actual = actual.getNextNode();
            System.out.println("Reproduciendo: " + actual.getData());
        }
    }

    // Mostrar actual
    public void mostrarActual() {
        if (actual != null) {
            System.out.println("Canción actual: " + actual.getData());
        }
    }

    // Mostrar lista
    public void mostrar() {
        if (isEmpty()) {
            System.out.println("Lista vacía");
            return;
        }

        Node<T> aux = firstNode;
        System.out.println("Lista de canciones:");

        do {
            System.out.println(aux.getData());
            aux = aux.getNextNode();
        } while (aux != firstNode);

        System.out.println();
    }

    // Eliminar canción
    public void eliminar(T dato) {
        if (isEmpty()) return;

        Node<T> actualNodo = firstNode;
        Node<T> anterior = lastNode;

        do {
            if (actualNodo.getData().equals(dato)) {

                // Si solo hay un nodo
                if (firstNode == lastNode) {
                    firstNode = null;
                    lastNode = null;
                    actual = null;
                } else {
                    anterior.setNextNode(actualNodo.getNextNode());

                    if (actualNodo == firstNode) {
                        firstNode = firstNode.getNextNode();
                        lastNode.setNextNode(firstNode);
                    }

                    if (actualNodo == lastNode) {
                        lastNode = anterior;
                        lastNode.setNextNode(firstNode);
                    }

                    if (actualNodo == actual) {
                        actual = actual.getNextNode();
                    }
                }

                size--;
                return;
            }

            anterior = actualNodo;
            actualNodo = actualNodo.getNextNode();

        } while (actualNodo != firstNode);
    }
}