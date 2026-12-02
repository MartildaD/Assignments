package datastructures;

public class MySet {

    private String[] elements;
    private int numberOfElements;

    public MySet() {
        elements = new String[10];
    }

    public MySet(int capacity) {
        elements = new String[capacity];
    }

    public boolean isEmpty() {
        return numberOfElements == 0;
    }

    public int size() {
        return numberOfElements;
    }

    public boolean add(String element) {
        if (contains(element)) {
            return false;
        }

        if (numberOfElements == elements.length) {
            return false;
        }

        elements[numberOfElements] = element;
        numberOfElements++;

        return true;
    }

    public boolean contains(String element) {
        return indexOf(element) != -1;
    }

    public boolean remove(String element) {
        int position = indexOf(element);

        if (position == -1) {
            return false;
        }

        for (int index = position; index < numberOfElements - 1; index++) {
            elements[index] = elements[index + 1];
        }

        numberOfElements--;
        elements[numberOfElements] = null;

        return true;
    }

    private int indexOf(String element) {
        for (int index = 0; index < numberOfElements; index++) {
            if (elements[index].equals(element)) {
                return index;
            }
        }

        return -1;
    }
}
