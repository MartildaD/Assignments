package datastructures;

public class MyArrayList {
    private String[] elements = new String[10];
    private int numberOfElements;

    public boolean isEmpty() {
        return numberOfElements == 0;
    }

    public void add(String element) {
        elements[numberOfElements] = element;
        numberOfElements++;
    }

    public int size() {
        return numberOfElements;
    }

    public String get(int index) {
        return elements[index];
    }

    public void set(int index, String element) {
        elements[index] = element;
    }

    public String remove(int index) {
        if (index < 0 || index >= numberOfElements) {
            return null;
        }

        String removedElement = elements[index];

        for (int position = index; position < numberOfElements - 1; position++) {
            elements[position] = elements[position + 1];
        }

        numberOfElements--;
        elements[numberOfElements] = null;

        return removedElement;

    }

    public boolean contains(String element) {
        return indexOf(element) != -1;
    }

    public int indexOf(String element) {
        for (int index = 0; index < numberOfElements; index++) {
            if (elements[index].equals(element)) {
                return index;
            }
        }

        return -1;
    }
}
