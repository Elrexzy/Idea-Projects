import org.junit.Test;
import static org.junit.Assert.*;
public class AirconditionerTest {

    @Test
    public void airConditionerCanBeSwitchedOn() {
        Airconditioner airconditioner = new Airconditioner();

        assertTrue(airconditioner.switchOn());
        assertTrue(airconditioner.isOn());
    }

    @Test
    public void airConditionerCanBeSwitchedOff() {
        Airconditioner airconditioner = new Airconditioner();

        airconditioner.switchOn();
        assertFalse(airconditioner.switchOff());
        assertFalse(airconditioner.isOn());
    }


    @Test
    public void temperatureShouldIncrease() {
        Airconditioner airconditioner = new Airconditioner();

        airconditioner.increaseTemperature();

        assertEquals(18, airconditioner.getTemperature());
    }

    @Test
    public void temperatureShouldDecrease() {
        Airconditioner airconditioner = new Airconditioner();

        airconditioner.decreaseTemperature();

        assertEquals(16, airconditioner.getTemperature());
    }

    @Test
    public void temperatureShouldNotExceed30() {
        Airconditioner airconditioner = new Airconditioner();

        for (int i = 0; i < 20; i++) {
            airconditioner.increaseTemperature();
        }

        assertEquals(30, airconditioner.getTemperature());
    }

    @Test
    public void temperatureShouldNotFallBelow16() {
        Airconditioner airconditioner = new Airconditioner();

        airconditioner.decreaseTemperature();

        assertEquals(16, airconditioner.getTemperature());
    }
}