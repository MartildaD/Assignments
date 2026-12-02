import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AirConditionerTest {

    @Test
    public void testThatAcIsOn_isOnTest() {
        AirConditioner eobAc = new AirConditioner();
        eobAc.turnOn();
        assertTrue(eobAc.isOn());

    }

    @Test
    public void testThatAcIsOff_isOffTest() {
        AirConditioner eobAc = new AirConditioner();
        eobAc.turnOn();
        eobAc.turnOff();
        assertFalse(eobAc.isOn());
    }

    @Test
    public void testThatWhenIIncreaseTempatureitIncreaseTest() {
        AirConditioner eobAc = new AirConditioner();
        eobAc.turnOn();
        eobAc.increaseTemperature();
        assertEquals(17, eobAc.getTemperature());
    }

    @Test
    public void testThatWhenIDecreaseTempatureitDecreaseTest() {
        AirConditioner eobAc = new AirConditioner();
        eobAc.turnOn();
        eobAc.increaseTemperature();
        eobAc.decreaseTemperature();
        assertEquals(16, eobAc.getTemperature());

    }

    @Test
    public void testThatWhenAcIsIncreasedBeyond30() {
        AirConditioner eobAc = new AirConditioner();
        eobAc.turnOn();
        eobAc.setTemperature(30);
            eobAc.increaseTemperature();
        assertEquals(30, eobAc.getTemperature());


    }
    @Test
    public void testThatWhenAcIsDecreasedBelow16(){
        AirConditioner eobAc = new AirConditioner();
        eobAc.turnOn();
        eobAc.setTemperature(16);
        eobAc.decreaseTemperature();
        assertEquals(16, eobAc.getTemperature());
        }

}