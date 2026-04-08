package laboratorio.Escenario2;

public class Historial<T> {

    private Node<T> actual;

    
    public void visitar(T pagina) {
        Node<T> nuevo = new Node<>(pagina);

        if (actual != null) {
            
            actual.nextNode = null;

            nuevo.prev = actual;
            actual.nextNode = nuevo;
        }

        actual = nuevo;
    }

    
    public void atras() {
        if (actual != null && actual.prev != null) {
            actual = actual.prev;
            System.out.println("Regresando a: " + actual.getData());
        } else {
            System.out.println("No hay página anterior");
        }
    }

    
    public void adelante() {
        if (actual != null && actual.nextNode != null) {
            actual = actual.nextNode;
            System.out.println("Avanzando a: " + actual.getData());
        } else {
            System.out.println("No hay página siguiente");
        }
    }

    // Mostrar página actual
    public void mostrarActual() {
        if (actual != null) {
            System.out.println("Página actual: " + actual.getData());
        } else {
            System.out.println("No hay páginas");
        }
    }
}