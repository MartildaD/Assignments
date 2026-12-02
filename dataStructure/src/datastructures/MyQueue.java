package datastructures;

public class MyQueue {

    private final String[] elements;
    private int numberOfElements;

    public MyQueue() {
        elements = new String[10];
    }

    public MyQueue(int capacity) {
        elements = new String[capacity];
    }

    public boolean isEmpty() {
        return numberOfElements == 0;
    }

    public boolean isFull() {
        return numberOfElements == elements.length;
    }

    public int size() {
        return numberOfElements;
    }

    public void enqueue(String element) {
        if (isFull()) {
            return;
        }

        elements[numberOfElements] = element;
        numberOfElements++;
    }

    public String dequeue() {
        if (isEmpty()) {
            return null;
        }

        String frontElement = elements[0];

        for (int index = 0; index < numberOfElements - 1; index++) {
            elements[index] = elements[index + 1];
        }

        numberOfElements--;
        elements[numberOfElements] = null;

        return frontElement;
    }

    public String peek() {
        if (isEmpty()) {
            return null;
        }

        return elements[0];
    }
}