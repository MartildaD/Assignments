import GeoPoliticalZone.GeoPoliticalZone;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class GeoPoliticalZoneTest {

    @Test
    public void testThatLagosIsInSouthWest() {
        assertEquals(GeoPoliticalZone.SOUTH_WEST, GeoPoliticalZone.findZone("Lagos"));
    }

    @Test
    public void testThatBenueIsInNorthCentral() {
        assertEquals(GeoPoliticalZone.NORTH_CENTRAL, GeoPoliticalZone.findZone("Benue"));
    }

    @Test
    public void testThatBornoIsInNorthEast() {
        assertEquals(GeoPoliticalZone.NORTH_EAST, GeoPoliticalZone.findZone("Borno"));
    }

    @Test
    public void testThatKanoIsInNorthWest() {
        assertEquals(GeoPoliticalZone.NORTH_WEST, GeoPoliticalZone.findZone("Kano"));
    }

    @Test
    public void testThatEnuguIsInSouthEast() {
        assertEquals(GeoPoliticalZone.SOUTH_EAST, GeoPoliticalZone.findZone("Enugu"));
    }

    @Test
    public void testThatRiversIsInSouthSouth() {
        assertEquals(GeoPoliticalZone.SOUTH_SOUTH, GeoPoliticalZone.findZone("Rivers"));
    }

    @Test
    public void testThatStateNameIsNotCaseSensitive() {
        assertEquals(GeoPoliticalZone.SOUTH_WEST, GeoPoliticalZone.findZone("lagos"));
        assertEquals(GeoPoliticalZone.SOUTH_WEST, GeoPoliticalZone.findZone("LAGOS"));
    }

    @Test
    public void testThatHyphenatedStatesAreFound() {
        assertEquals(GeoPoliticalZone.SOUTH_SOUTH, GeoPoliticalZone.findZone("Akwa-Ibom"));
        assertEquals(GeoPoliticalZone.SOUTH_SOUTH, GeoPoliticalZone.findZone("Cross-River"));
    }

    @Test
    public void testThatFctIsInNorthCentral() {
        assertEquals(GeoPoliticalZone.NORTH_CENTRAL, GeoPoliticalZone.findZone("FCT"));
    }

    @Test
    public void testThatUnknownStateReturnsNull() {
        assertNull(GeoPoliticalZone.findZone("Texas"));
    }

    @Test
    public void testThatEmptyInputReturnsNull() {
        assertNull(GeoPoliticalZone.findZone(""));
    }
}