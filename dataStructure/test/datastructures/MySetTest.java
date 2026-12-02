package datastructures;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class MySetTest {

    private MySet mySet;

    @Before
    public void setUp() {
        mySet = new MySet();
    }

    @Test
    public void newSet_isEmpty() {
        assertTrue(mySet.isEmpty());
    }

    @Test
    public void addOneElement_setIsNotEmpty() {
        mySet.add("sugar");

        assertFalse(mySet.isEmpty());
    }

    @Test
    public void addOneElement_setContainsIt() {
        mySet.add("sugar");

        assertTrue(mySet.contains("sugar"));
    }

    @Test
    public void elementNeverAdded_setIsNotContained() {
        mySet.add("sugar");

        assertFalse(mySet.contains("salt"));
    }

    @Test
    public void addThreeDifferentElements_setSizeIsThree() {
        mySet.add("sugar");
        mySet.add("salt");
        mySet.add("pepper");

        assertEquals(3, mySet.size());
    }

    @Test
    public void addSameElementTwice_setSizeIsOne() {
        mySet.add("sugar");
        mySet.add("sugar");

        assertEquals(1, mySet.size());
    }

    @Test
    public void addSameElement_returnsFalse() {
        mySet.add("sugar");

        boolean wasAdded = mySet.add("sugar");

        assertFalse(wasAdded);
    }

    @Test
    public void removeElement_setNoLongerContainsIt() {
        mySet.add("sugar");
        mySet.add("salt");

        mySet.remove("sugar");

        assertFalse(mySet.contains("sugar"));
        assertTrue(mySet.contains("salt"));
        assertEquals(1, mySet.size());
    }

    @Test
    public void removeElementNotInSet_returnsFalseAndSizeIsUnchanged() {
        mySet.add("sugar");

        boolean wasRemoved = mySet.remove("salt");

        assertFalse(wasRemoved);
        assertEquals(1, mySet.size());
    }

    @Test
    public void addThenRemove_elementCanBeAddedAgain() {
        mySet.add("sugar");
        mySet.remove("sugar");

        boolean wasAdded = mySet.add("sugar");

        assertTrue(wasAdded);
        assertTrue(mySet.contains("sugar"));
    }
}