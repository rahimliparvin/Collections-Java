public class Node<E> {
    private E data;
    public Node<E> next;
    public Node<E> previous;

    public E getData() {
        return data;
    }

    public void setData(E data) {
        this.data = data;
    }
}
