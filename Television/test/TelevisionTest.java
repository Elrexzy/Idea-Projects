import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TelevisionTest {

    @Test
    public void testThatTelevisionIsInitiallyOff() {
        Television television = new Television();

        assertFalse(television.isOn());
    }

    @Test
    public void testThatTelevisionCanBeTurnedOn() {
        Television television = new Television();

        television.switchOn();

        assertTrue(television.isOn());
    }

    @Test
    public void testThatTelevisionCanBeTurnedOff() {
        Television television = new Television();

        television.switchOn();
        television.switchOff();

        assertFalse(television.isOn());
    }


    @Test
    public void testThatVolumeIsInitially50() {
        Television television = new Television();

        assertEquals(50, television.getVolume());
    }

    @Test
    public void testThatVolumeCannotIncreaseWhenTVIsOff() {
        Television television = new Television();

        int initialVolume = television.getVolume();

        television.increaseVolume();

        assertEquals(initialVolume, television.getVolume());
    }

    @Test
    public void testThatVolumeCanIncreaseWhenTVIsOn() {
        Television television = new Television();

        television.switchOn();
        television.increaseVolume();

        assertEquals(51, television.getVolume());
    }

    @Test
    public void testThatVolumeCannotExceed100() {
        Television television = new Television();

        television.switchOn();

        for (int i = 0; i < 60; i++) {
            television.increaseVolume();
        }

        assertEquals(100, television.getVolume());
    }

    @Test
    public void testThatVolumeCannotDecreaseWhenTVIsOff() {
        Television television = new Television();

        int initialVolume = television.getVolume();

        television.decreaseVolume();

        assertEquals(initialVolume, television.getVolume());
    }

    @Test
    public void testThatVolumeCanDecreaseWhenTVIsOn() {
        Television television = new Television();

        television.switchOn();
        television.decreaseVolume();

        assertEquals(49, television.getVolume());
    }

    @Test
    public void testThatVolumeCannotGoBelowZero() {
        Television television = new Television();

        television.switchOn();

        for (int i = 0; i < 60; i++) {
            television.decreaseVolume();
        }

        assertEquals(0, television.getVolume());
    }

    @Test
    public void testThatChannelIsInitially3() {
        Television television = new Television();

        assertEquals(3, television.getChannel());
    }

    @Test
    public void testThatChannelCannotChangeWhenTVIsOff() {
        Television television = new Television();

        television.changeChannel();

        assertEquals(3, television.getChannel());
    }

    @Test
    public void testThatChannelCanIncreaseWhenTVIsOn() {
        Television television = new Television();

        television.switchOn();
        television.changeChannel();

        assertEquals(4, television.getChannel());
    }

    @Test
    public void testThatChannelCannotExceed100() {
        Television television = new Television();

        television.switchOn();

        for (int i = 0; i < 110; i++) {
            television.changeChannel();
        }

        assertEquals(100, television.getChannel());
    }

    @Test
    public void testThatChannelCannotDecreaseWhenTVIsOff() {
        Television television = new Television();

        television.decreaseChannel();

        assertEquals(3, television.getChannel());
    }

    @Test
    public void testThatChannelCanDecreaseWhenTVIsOn() {
        Television television = new Television();

        television.switchOn();
        television.decreaseChannel();

        assertEquals(2, television.getChannel());
    }

    @Test
    public void testThatChannelCannotGoBelow1() {
        Television television = new Television();

        television.switchOn();

        for (int i = 0; i < 5; i++) {
            television.decreaseChannel();
        }

        assertEquals(1, television.getChannel());
    }


    @Test
    public void testThatTelevisionIsInitiallyNotMuted() {
        Television television = new Television();

        assertFalse(television.isMuted());
    }

    @Test
    public void testThatTelevisionCanBeMutedWhenOn() {
        Television television = new Television();

        television.switchOn();
        television.mute();

        assertTrue(television.isMuted());
    }

    @Test
    public void testThatTelevisionCannotBeMutedWhenOff() {
        Television television = new Television();

        television.mute();

        assertFalse(television.isMuted());
    }

    
}