import java.util.NoSuchElementException;

public class CircularArrayQueue<T> implements SimpleQueue<T> {
    private Object[] elements = new Object[4];
    private int head, tail, size;

    public void enqueue(T item) {
        if (size == elements.length) {
            Object[] newArray = new Object[size * 2];

            for (int i = 0; i < size; i++)
                newArray[i] = elements[(head + i) % elements.length];

            elements = newArray;
            head = 0;
            tail = size;
        }

        elements[tail] = item;
        tail = (tail + 1) % elements.length;
        size++;
    }

    public T dequeue() {
        T item = peek();
        elements[head] = null;
        head = (head + 1) % elements.length;
        size--;
        return item;
    }

    public T peek() {
        if (isEmpty())
            throw new NoSuchElementException();

        return (T) elements[head];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public int capacity() {
        return elements.length;
    }

    public String toString() {
        String text = "[";

        for (int i = 0; i < size; i++) {
            if (i > 0)
                text += ", ";

            text += elements[(head + i) % elements.length];
        }

        return text + "]";
    }
}
