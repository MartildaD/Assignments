package datastructures;

public class MyMap {
    private String[] keys = new String[10];
    private String[] values = new String[10];
    private int numberOfEntries;
    public boolean newMap_isEmpty() {
        return numberOfEntries == 0;
    }

    public void put(String key, String value) {
        int position = indexOfKey(key);
        if(position != -1){
            values[position] = value;
            return;
        }
        keys[numberOfEntries] = key;
        values[numberOfEntries] = value;
        numberOfEntries++;
    }

    public int size() {
        return numberOfEntries;
    }

    public String get(String key) {
        int position = indexOfKey(key);
        if (position == -1){
            return null;
        }
        return values[position];
    }

    private int indexOfKey(String key) {
        for (int index = 0; index < numberOfEntries; index++) {
            if (keys[index].equals(key)) {
                return index;
            }
        }
        return -1;
    }

    public boolean containsKey(String key) {
        return indexOfKey(key) != -1;
    }

    public String remove(String key) {
        int position = indexOfKey(key);
        if (position == -1){
            return null;
        }
        String removedValue = values[position];

        for (int index = position; index < numberOfEntries - 1; index++) {
            keys[index] = keys[index + 1];
            values[index] = values[index + 1];
        }

        numberOfEntries--;
        keys[numberOfEntries] = null;
        values[numberOfEntries] = null;

        return removedValue;
    }
}
