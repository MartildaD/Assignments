import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BikeTest {

    @Test
    public void testThatTheBikeCanBeTurnedOn() {
        Bike myBike = new Bike();
        myBike.turnOn();
        assertTrue(myBike.isOn());
    }

    @Test
    public void testThatBikeCanBeTurnedOff() {
        Bike myBike = new Bike();
        myBike.turnOn();
        myBike.turnOff();
        assertFalse(myBike.isOn());
    }

    @Test
    public void testThatGearOneAcceleratesByOne() {
        Bike myBike = new Bike();
        myBike.turnOn();
        myBike.setSpeed(15);
        myBike.accelerate();
        assertEquals(16, myBike.getSpeed());

    }

    @Test
    public void testThatGearTwoAcceleratesByTwo() {
        Bike myBike = new Bike();
        myBike.turnOn();
        myBike.setSpeed(24);
        myBike.accelerate();
        assertEquals(26, myBike.getSpeed());
    }

    @Test
    public void testThatGearThreeAcceleratesByThree() {
        Bike myBike = new Bike();
        myBike.turnOn();
        myBike.setSpeed(35);
        myBike.accelerate();
        assertEquals(38, myBike.getSpeed());

    }
    @Test
    public void testThatGearFourAcceleratesByFour() {
        Bike myBike = new Bike();
        myBike.turnOn();
        myBike.setSpeed(44);
        myBike.accelerate();
        assertEquals(48, myBike.getSpeed());
    }
    @Test
    public void testThatGearOneDecceleratesByOne() {
        Bike myBike = new Bike();
        myBike.turnOn();
        myBike.setSpeed(15);
        myBike.deccelerate();
        assertEquals(14, myBike.getSpeed());
    }
    @Test
    public void testThatGearTwoDecceleratesByTwo() {
        Bike myBike = new Bike();
        myBike.turnOn();
        myBike.setSpeed(24);
        myBike.deccelerate();
        assertEquals(22, myBike.getSpeed());
    }
    @Test
    public void testThatGearThreeDecceleratesByThree() {
        Bike myBike = new Bike();
        myBike.turnOn();
        myBike.setSpeed(35);
        myBike.deccelerate();
        assertEquals(32, myBike.getSpeed());
    }
    @Test
    public void testThatGearFourDecceleratesByFour() {
        Bike myBike = new Bike();
        myBike.turnOn();
        
        myBike.setSpeed(44);
        myBike.deccelerate();
        assertEquals(40, myBike.getSpeed());
    }
    @Test
    public void testThatGearSpeedChanges(){
        Bike myBike = new Bike();
        myBike.turnOn();

        myBike.setSpeed(20);
        assertEquals(1, myBike.getGear());

        myBike.setSpeed(21);
        assertEquals(2, myBike.getGear());

        myBike.setSpeed(30);
        assertEquals(2, myBike.getGear());

        myBike.setSpeed(31);
        assertEquals(3, myBike.getGear());

        myBike.setSpeed(40);
        assertEquals(3, myBike.getGear());

        myBike.setSpeed(41);
        assertEquals(4, myBike.getGear());


    }
}
