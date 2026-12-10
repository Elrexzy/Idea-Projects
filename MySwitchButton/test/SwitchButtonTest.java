import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SwitchButtonTest {

    @Test
    public void testThatTheDefaultStateOfMyToggleButton_IsOn() {
        SwitchButton button = new SwitchButton();
        assertEquals("ON", button.currentState());
    }

    @Test
    public void testThatICanToggleMySwitchButtonFrom_OnState_ToAutoOnState() {
        ButtonState state = new OnState();

        assertEquals("AUTO ON", state.next().name());
    }

    @Test
    public void testThatICanToggleMySwitchButtonFrom_AutoOnState_ToOffState() {
        ButtonState state = new AutoOnState();

        assertEquals("OFF", state.next().name());
    }

    @Test
    public void testThatICanToggleMySwitchButtonFrom_OffState_ToAutoOffState() {
        ButtonState state = new OffState();

        assertEquals("AUTO OFF", state.next().name());
    }

    @Test
    public void testThatICanToggleMySWitchButtonFrom_AutoOffState_BackToOnState() {
        ButtonState state = new AutoOffState();

        assertEquals("ON", state.next().name());
    }
    @Test
    public void testThatMyToggleButtonCanCycleFourStateFrom_On_AutoOn_Off_AutoOff() {
        SwitchButton button = new SwitchButton();

        button.press();
        assertEquals("ON", button.currentState());

        button.press();
        assertEquals("AUTO ON", button.currentState());

        button.press();
        assertEquals("OFF", button.currentState());

        button.press();
        assertEquals("AUTO OFF", button.currentState());

    }

    @Test
    public void testThatMyToggleButtonRepeatsTheCycle_On_AutoOn_Off_AutoOff_AfterFullRotation() {
        SwitchButton button = new SwitchButton();

        button.press();
        button.press();
        button.press();
        button.press();

        button.press();
        assertEquals("AUTO ON", button.currentState());

        button.press();
        assertEquals("OFF", button.currentState());

        button.press();
        assertEquals("AUTO OFF", button.currentState());

        button.press();
        assertEquals("ON", button.currentState());
    }

}



