import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CycleCheckTest {
    @Test
    public void testThatDateCanBeCreated(){
        CycleCheck myDate = new CycleCheck(1, 6, 2027);
        assertEquals (1, myDate.getDay());
        assertEquals (6, myDate.getMonth());
        assertEquals (2027, myDate.getYear());
    }

    @Test
    public void testThatDateCanBeAddedWithinAMonth() {
        CycleCheck myDate = new CycleCheck(1, 6, 2027);
        CycleCheck newDate = myDate.plusDays(14);
        assertEquals(15, newDate.getDay());
        assertEquals(6, newDate.getMonth());
        assertEquals(2027, newDate.getYear());
    }

    @Test
    public void testThatNewDatesCanGoIntoNextMonth(){

        CycleCheck myDate = new CycleCheck(20, 6, 2027);
        CycleCheck newDate = myDate.plusDays(14);
        assertEquals(4, newDate.getDay());
        assertEquals(7, newDate.getMonth());
    }

}
