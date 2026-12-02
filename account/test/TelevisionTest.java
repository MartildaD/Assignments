import org.junit.jupiter.api.Test;



import static org.junit.jupiter.api.Assertions.*;

public class TelevisionTest {
    @Test
    public void testThatTvCanBeTurnedOn() {
        Television myTv = new Television();
        myTv.turnOn();
        assertTrue(myTv.isOn);
    }

    @Test
    public void testThatTvCanBeTurnedOff() {
        Television myTv = new Television();
        myTv.turnOn();
        myTv.turnoff();
        assertFalse(myTv.isOn);
    }

    @Test
    public void testThatTvVolumeCanBeIncreased(){
        Television myTv = new Television();
        myTv.turnOn();
        myTv.increaseVolume();
        assertEquals(1, myTv.getVolume());

    }

    @Test
    public void testThatTvVolumeCanBeDecreased(){
        Television myTv = new Television();
        myTv.turnOn();
        myTv.increaseVolume();
        myTv.decreaseVolume();
        assertEquals(1, myTv.getVolume());
    }

    @Test
    public void testThatTvStartOnChannelOne(){
        Television myTV = new Television();
        myTV.turnOn();
        assertEquals(1, myTV.getChannel());
    }

    @Test
    public void testThatChannelCanBeChanged(){
        Television myTV = new Television();
        myTV.turnOn();
        myTV.nextChannel();
        assertEquals(2, myTV.getChannel());
    }
    @Test
    public void testThatChannelCanGoDown(){
        Television myTV = new Television();
        myTV.turnOn();
        myTV.setChannel(10);
        myTV.previousChannel();
        assertEquals(9, myTV.getChannel());
    }

    @Test
    public void testThatInvalidChannelAreIgnored(){
        Television myTV = new Television();
        myTV.turnOn();
        myTV.setChannel(150);
        assertEquals(1, myTV.getChannel());
    }

    @Test
    public void testThatChannelCannotChangeWhenTvIsOff(){
        Television myTV = new Television();
        myTV.nextChannel();
        assertEquals(1, myTV.getChannel());
    }

}
