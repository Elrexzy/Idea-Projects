import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DiariesTest {

    @Test
    public void testThatICanAddADiary() {

        Diaries diaries = new Diaries();

        diaries.add("Elrexzy", "1234");

        assertNotNull(diaries.findByUsername("Elrexzy"));
    }

    @Test
    public void testThatICanFindADiaryByUsername() {

        Diaries diaries = new Diaries();

        diaries.add("Elrexzy", "1234");
        diaries.add("John", "5678");

        Diary diary = diaries.findByUsername("John");

        assertNotNull(diary);
        assertEquals("John", diary.getUsername());
    }

    @Test
    public void testThatICannotFindADiaryThatDoesNotExist() {

        Diaries diaries = new Diaries();

        assertNull(diaries.findByUsername("Unknown"));
    }

    @Test
    public void testThatICanDeleteADiaryWithCorrectPassword() {

        Diaries diaries = new Diaries();

        diaries.add("Elrexzy", "1234");

        diaries.delete("Elrexzy", "1234");

        assertNull(diaries.findByUsername("Elrexzy"));
    }

    @Test
    public void testThatICannotDeleteADiaryWithIncorrectPassword() {

        Diaries diaries = new Diaries();

        diaries.add("Elrexzy", "1234");

        assertThrows(IllegalArgumentException.class,() -> diaries.delete("Elrexzy", "1237"));

        assertNotNull(diaries.findByUsername("Elrexzy"));
    }
}


