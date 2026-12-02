import org.junit.Before;
import org.junit.Test;
import datastructures.MyQueue;

import static org.junit.Assert.*;

public class MyQueueTest {

    public MyQueue myQueue;

    @Before
    public void setUp() {
        myQueue = new MyQueue();
    }

    @Test
    public void newQueue_isEmpty() {
        assertTrue(myQueue.isEmpty());
    }

    @Test
    public void enqueueOneElement_queueIsNotEmpty() {
        myQueue.enqueue("sugar");

        assertFalse(myQueue.isEmpty());
    }

    @Test
    public void enqueueThreeElements_sizeIsThree() {
        myQueue.enqueue("sugar");
        myQueue.enqueue("salt");
        myQueue.enqueue("pepper");

        assertEquals(3, myQueue.size());
    }

    @Test
    public void peek_returnsFrontElementWithoutRemovingIt() {
        myQueue.enqueue("sugar");
        myQueue.enqueue("salt");

        String frontElement = myQueue.peek();

        assertEquals("sugar", frontElement);
        assertEquals(2, myQueue.size());
    }

    @Test
    public void dequeueAfterEnqueue_returnsThatElementAndQueueIsEmpty() {
        myQueue.enqueue("sugar");

        String dequeuedElement = myQueue.dequeue();

        assertEquals("sugar", dequeuedElement);
        assertTrue(myQueue.isEmpty());
    }

    @Test
    public void enqueueThreeElements_dequeueReturnsThemInSameOrder() {
        myQueue.enqueue("sugar");
        myQueue.enqueue("salt");
        myQueue.enqueue("pepper");

        assertEquals("sugar", myQueue.dequeue());
        assertEquals("salt", myQueue.dequeue());
        assertEquals("pepper", myQueue.dequeue());
    }

    @Test
    public void dequeueOnEmptyQueue_returnsNull() {
        assertNull(myQueue.dequeue());
    }

    @Test
    public void queueWithCapacityThree_isFullAfterThreeEnqueues() {
        MyQueue smallQueue = new MyQueue(3);

        smallQueue.enqueue("sugar");
        smallQueue.enqueue("salt");
        smallQueue.enqueue("pepper");

        assertTrue(smallQueue.isFull());
    }

    @Test
    public void enqueueOnFullQueue_isIgnored() {
        MyQueue smallQueue = new MyQueue(3);
        smallQueue.enqueue("sugar");
        smallQueue.enqueue("salt");
        smallQueue.enqueue("pepper");

        smallQueue.enqueue("rice");

        assertEquals(3, smallQueue.size());
        assertEquals("sugar", smallQueue.peek());
    }

    @Test
    public void dequeueFromFullQueue_makesRoomForNewElement() {
        MyQueue smallQueue = new MyQueue(3);
        smallQueue.enqueue("sugar");
        smallQueue.enqueue("salt");
        smallQueue.enqueue("pepper");

        smallQueue.dequeue();
        smallQueue.enqueue("rice");

        assertEquals("salt", smallQueue.dequeue());
        assertEquals("pepper", smallQueue.dequeue());
        assertEquals("rice", smallQueue.dequeue());
    }
}