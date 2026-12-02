package datastructures;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class MyArrayListTest {

    private MyArrayList myList;

    @Before
    public void setUp(){
        myList = new MyArrayList();
    }

    @Test
    public void newList_isEmpty(){
        assertTrue(myList.isEmpty());
    }

    @Test
    public void addOneElement_sizeIsOne(){
        myList.add("Sugar");
        assertEquals(1, myList.size());
    }

    @Test
    public void addTwoElementsAndReturnThemByIndex(){
        myList.add("Sugar");
        myList.add("Salt");

        assertEquals("Sugar", myList.get(0));
        assertEquals("Salt", myList.get(1));
    }

    @Test
    public void elementsWithInvalidIndex_returnsNull(){
        myList.add("Sugar");
        assertNull(myList.get(5));

    }

    @Test
    public void addSameElementsTwice_SizeIsTwo(){
        myList.add("Sugar");
        myList.add("Sugar");

        assertEquals(2, myList.size());

    }

    @Test
    public void replaceElementAtIndex(){
        myList.add("Sugar");
        myList.add("Salt");

        myList.set(1, "Pepper");

        assertEquals("Pepper", myList.get(1));
        assertEquals(2, myList.size());
    }

    @Test
    public void removeByIndex_returnsElementAndShiftsTheRest() {
        myList.add("sugar");
        myList.add("salt");
        myList.add("pepper");

        String removedElement = myList.remove(0);

        assertEquals("sugar", removedElement);
        assertEquals("salt", myList.get(0));
        assertEquals("pepper", myList.get(1));
        assertEquals(2, myList.size());
    }
    @Test
    public void returnsTrueOnlyForAddedElements(){
        myList.add("Sugar");

        assertTrue(myList.contains("Sugar"));
        assertFalse(myList.contains("Salt"));
    }
}
