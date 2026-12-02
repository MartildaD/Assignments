package datastructures;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class MyStackTest {

    private MyStack myStack;

    @Before
    public void setUp() {
        myStack = new MyStack();
    }

    @Test
    public void newStack_isEmpty() {
        assertTrue(myStack.isEmpty());
    }

    @Test
    public void newStack_sizeIsZero() {
        assertEquals(0, myStack.size());
    }

    @Test
    public void pushOneElement_stackIsNotEmpty() {
        myStack.push("sugar");

        assertFalse(myStack.isEmpty());
    }

    @Test
    public void pushThreeElements_sizeIsThree() {
        myStack.push("sugar");
        myStack.push("salt");
        myStack.push("pepper");

        assertEquals(3, myStack.size());
    }

    @Test
    public void peek_returnsTopElementWithoutRemovingIt() {
        myStack.push("sugar");

        String topElement = myStack.peek();

        assertEquals("sugar", topElement);
        assertEquals(1, myStack.size());
    }

    @Test
    public void popAfterPush_returnsThatElementAndStackIsEmpty() {
        myStack.push("sugar");

        String poppedElement = myStack.pop();

        assertEquals("sugar", poppedElement);
        assertTrue(myStack.isEmpty());
    }

    @Test
    public void pushTwoElements_popReturnsLastPushed() {
        myStack.push("sugar");
        myStack.push("salt");

        assertEquals("salt", myStack.pop());
        assertEquals("sugar", myStack.pop());
    }

    @Test
    public void popOnEmptyStack_returnsNull() {
        assertNull(myStack.pop());
    }

    @Test
    public void stackWithCapacityThree_isFullAfterThreePushes() {
        MyStack smallStack = new MyStack(3);

        smallStack.push("sugar");
        smallStack.push("salt");
        smallStack.push("pepper");

        assertTrue(smallStack.isFull());
    }

    @Test
    public void pushOnFullStack_isIgnored() {
        MyStack smallStack = new MyStack(3);
        smallStack.push("sugar");
        smallStack.push("salt");
        smallStack.push("pepper");

        smallStack.push("rice");

        assertEquals(3, smallStack.size());
        assertEquals("pepper", smallStack.peek());
    }
}