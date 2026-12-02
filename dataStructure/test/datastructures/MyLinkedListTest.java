package datastructures;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class MyLinkedListTest {
    private MyLinkedList myLinkedList;

    @Before
    public void setUp(){
        myLinkedList = new MyLinkedList();
    }

    @Test
    public void newList_isEmpty(){
        assertTrue(myLinkedList.isEmpty());
    }

    @Test
    public void addFirstElement_itBecomesFirst(){
        myLinkedList.addFirst("Sugar");
        assertEquals("Sugar", myLinkedList.getFirst());
    }


















}
