package laboratorio.Escenario3;

public class Node<T> {

    T data;
    Node<T> nextNode;
    Node<T> prev;

    public Node(T data) {
        this.data = data;
        this.nextNode = null;
        this.prev= null;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public Node<T> getNextNode() {
        return nextNode;
    }

    public void setNextNode(Node<T> nextNode) {
        this.nextNode = nextNode;
    }
}