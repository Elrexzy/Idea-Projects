import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class GeopoliticalZonesTest {


    @Nested
    class VerifyStateTest {
        private VerifyState verifyState;

        @BeforeEach
        public void setup(){
            verifyState = new VerifyState();
        }

        @Test
        public void testThatWhenIGetAState_GeopoliticalZoneIsReturned(){
            String state = "Gombe";
            String geopoliticalZone = verifyState.check(state);
            assertEquals("NORTHEAST",geopoliticalZone);
        }

        @Test
        public void testThatWhenIGetAnInvalidState_ErrorIsThrown(){
            String state = "Alabama";
            String geopoliticalZone = verifyState.check(state);
            assertEquals("",geopoliticalZone);
            assertThrows( IllegalArgumentException.class, () -> verifyState.check(state));

            try {
                verifyState.check(state);
            }catch (Exception ex){
                assertEquals("State Not Found", ex.getMessage());
            }
        }

    }
}
