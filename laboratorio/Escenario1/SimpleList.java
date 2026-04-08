package laboratorio.Escenario1;

public class SimpleList<T> {

    private int size;
    private Node<T> firstNode;
    private Node<T> lastNode;

    public SimpleList() {
        this.size = 0;
        this.firstNode = null;
        this.lastNode = null;
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    // Agregar al inicio
    public void addFirst(T valor) {
        Node<T> newNode = new Node<>(valor);

        if (isEmpty()) {
            firstNode = newNode;
            lastNode = newNode;
        } else {
            newNode.setNextNode(firstNode);
            firstNode = newNode;
        }
        size++;
    }

    // Agregar al final
    public void addLast(T data) {
        Node<T> newNode = new Node<>(data);

        if (isEmpty()) {
            firstNode = newNode;
            lastNode = newNode;
        } else {
            lastNode.setNextNode(newNode);
            lastNode = newNode;
        }
        size++;
    }

    // Eliminar primero (cola)
    public void remove() {
        if (isEmpty()) {
            System.out.println("No hay clientes en espera");
            return;
        }

        System.out.println("Atendiendo a: " + firstNode.getData());
        firstNode = firstNode.getNextNode();
        size--;

        if (firstNode == null) {
            lastNode = null;
        }
    }

    // Buscar
    public boolean buscar(T dato) {
        Node<T> actual = firstNode;

        while (actual != null) {
            if (actual.getData().equals(dato)) {
                return true;
            }
            actual = actual.getNextNode();
        }
        return false;
    }

    // Ver próximo
    public T verProximo() {
        if (isEmpty()) {
            return null;
        }
        return firstNode.getData();
    }

    // Mostrar lista
    public void mostrar() {
        if (isEmpty()) {
            System.out.println("Lista de turnos vacía");
            return;
        }

        Node<T> actual = firstNode;
        System.out.println("Lista de turnos pendientes:");

        while (actual != null) {
            System.out.println(actual.getData());
            actual = actual.getNextNode();
        }
        System.out.println();
    }
}