package datastructures;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;


public class MyMapTest {
    private MyMap stateToZone;

    @Before
    public void setUp(){
        stateToZone = new MyMap();
    }

    @Test
    public void newMap_isEmpty() {
        assertTrue(stateToZone.newMap_isEmpty());
    }
    @Test
    public void putOneState_sizeIsOne(){
        stateToZone.put("Lagos", "South West");
        assertEquals(1, stateToZone.size());
    }
    @Test
    public void putKey_returnsItsValue(){
        stateToZone.put("Lagos", "South West");
        assertEquals("South West", stateToZone.get("Lagos"));
    }

    @Test
    public void keyNotInMap_returnsNull(){
        stateToZone.put("Lagos", "South West");
        assertNull(stateToZone.get("Kano"));

    }

    @Test
    public void putTwoDifferentKeys_sizeIsTwo(){
        stateToZone.put("Kogi", "North East");
        stateToZone.put("Kano", "North West");
        assertEquals(2, stateToZone.size());

    }

    @Test
    public void putSameKeyTwice_replacesValueAndSizeStillStaysAtOne(){
        stateToZone.put("Kogi", "North East");
        stateToZone.put("Kogi", "North Central");

        assertEquals("North Central", stateToZone.get("Kogi"));
        assertEquals(1, stateToZone.size());
    }

    @Test
    public void returnsTrueOnlyForAddedKeys(){
        stateToZone.put("Lagos", "South West");

        assertTrue(stateToZone.containsKey("Lagos"));
        assertFalse(stateToZone.containsKey("Enugu"));

    }

    @Test
    public void removeMiddleKey_otherKeysStillWork(){
        stateToZone.put("Lagos", "South West");
        stateToZone.put("Kano", "North West");
        stateToZone.put("Enugu", "South East");

        stateToZone.remove("Kano");

        assertEquals("South West", stateToZone.get("Lagos"));
        assertEquals("South East", stateToZone.get("Enugu"));
        assertEquals(2, stateToZone.size());
    }

}