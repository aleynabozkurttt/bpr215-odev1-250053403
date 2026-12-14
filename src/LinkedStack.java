import java.util.NoSuchElementException;

public class LinkedStack<T> implements SimpleStack<T> {
    private Node<T> top;
    private int size;

    public void push(T item) {
        Node<T> node = new Node<>(item);
        node.next = top;
        top = node;
        size++;
    }

    public T pop() {
        T value = peek();
        top = top.next;
        size--;
        return value;
    }

    public T peek() {
        if (isEmpty())
            throw new NoSuchElementException();
        return top.value;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public void clear() {
        top = null;
        size = 0;
    }

    public String toString() {
        String text = "[";
        Node<T> node = top;

        while (node != null) {
            text += node.value;
            node = node.next;
            if (node != null)
                text += ", ";
        }

        return text + "]";
    }
}
