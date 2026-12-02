package datastructures;

public class MyStack {
    private final String[] elements;
    private int numberOfElements;

    public MyStack() {
        elements = new String[10];
    }

    public MyStack(int capacity) {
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

    public void push(String element) {
        if (isFull()) {
            return;
        }

        elements[numberOfElements] = element;
        numberOfElements++;
    }

    public String pop() {
        if (isEmpty()) {
            return null;
        }

        numberOfElements--;
        String topElement = elements[numberOfElements];
        elements[numberOfElements] = null;

        return topElement;
    }

    public String peek() {
        if (isEmpty()) {
            return null;
        }

        return elements[numberOfElements - 1];
    }
}