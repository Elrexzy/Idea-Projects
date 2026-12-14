import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DiaryTest {

    @Test
    public void testThatDiaryIsLockedWhenCreated() {
        Diary diary = new Diary("Elrexzy", "1234");

        assertTrue(diary.isLocked());
    }

    @Test
    public void testThatICanUnlockMyDiary_IfCorrectPasswordIsInputted() {
        Diary diary = new Diary("Elrexzy", "1234");

        diary.unlockDiary("1234");

        assertFalse(diary.isLocked());
    }

    @Test
    public void testThatWhenAnIncorrectPasswordIsInputted_MyDiaryRemainsLocked() {
        Diary diary = new Diary("Elrexzy", "1234");

        assertThrows(IllegalArgumentException.class,
                () -> diary.unlockDiary("1237"));

        assertTrue(diary.isLocked());
    }

    @Test
    public void testThatICanLockMyDiary() {
        Diary diary = new Diary("Elrexzy", "1234");

        diary.unlockDiary("1234");
        diary.lockDiary();

        assertTrue(diary.isLocked());
    }

    @Test
    public void testThatICanCreateAnEntry() {
        Diary diary = new Diary("Elrexzy", "1234");

        diary.unlockDiary("1234");

        diary.createEntry("My first day at semicolon", "How i started my programming journey");

        assertEquals(1, diary.getNumberOfEntries());
    }

    @Test
    public void testThatICannotCreateEntryWhenDiaryIsLocked() {
        Diary diary = new Diary("Elrexzy", "1234");

        assertThrows(IllegalStateException.class,
                () -> diary.createEntry("First entry", "First body"));

        assertEquals(0, diary.getNumberOfEntries());
    }

    @Test
    public void testThatICanDeleteAnEntry() {
        Diary diary = new Diary("Elrexzy", "1234");

        diary.unlockDiary("1234");

        diary.createEntry("First", "First body");
        diary.createEntry("Second", "Second body");

        diary.deleteEntry(1);

        assertEquals(1, diary.getNumberOfEntries());
    }

    @Test
    public void testThatIDeleteTheCorrectEntry() {
        Diary diary = new Diary("Elrexzy", "1234");

        diary.unlockDiary("1234");

        diary.createEntry("First", "First body");
        diary.createEntry("Second", "Second body");

        diary.deleteEntry(1);

        assertNull(diary.findEntryById(1));
        assertNotNull(diary.findEntryById(2));
    }

    @Test
    public void testThatICanFindAnEntryById() {
        Diary diary = new Diary("Elrexzy", "1234");

        diary.unlockDiary("1234");

        diary.createEntry("My first day", "Learning Java");

        Entry entry = diary.findEntryById(1);

        assertNotNull(entry);
        assertEquals("My first day", entry.getTitle());
    }

    @Test
    public void testThatICanUpdateAnEntry() {
        Diary diary = new Diary("Elrexzy", "1234");

        diary.unlockDiary("1234");

        diary.createEntry("Old title", "Old body");

        diary.updateEntry(1, "New title", "New body");

        Entry entry = diary.findEntryById(1);

        assertEquals("New title", entry.getTitle());
        assertEquals("New body", entry.getBody());
    }

    @Test
    public void testThatICannotFindAnEntryThatDoesNotExist() {
        Diary diary = new Diary("Elrexzy", "1234");

        diary.unlockDiary("1234");

        assertNull(diary.findEntryById(100));
    }
}