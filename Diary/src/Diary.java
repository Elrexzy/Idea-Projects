import java.util.ArrayList;
import java.util.List;

public class Diary {

    private String username;
    private String password;
    private boolean isLocked;
    private List<Entry> entries = new ArrayList<>();
    private int nextEntryId = 1;

    public Diary(String username, String password) {
        this.username = username;
        this.password = password;
        this.isLocked = true;
    }

    public void unlockDiary(String password) {
        if (!this.password.equals(password)) {
            throw new IllegalArgumentException("Incorrect password");
        }

        this.isLocked = false;
    }

    public void lockDiary() {
        this.isLocked = true;
    }

    public boolean isLocked() {
        return isLocked;
    }

    public void createEntry(String title, String body) {

        if (isLocked) {
            throw new IllegalStateException("Diary is locked");
        }

        Entry entry = new Entry(nextEntryId, title, body);

        entries.add(entry);

        nextEntryId++;
    }

    public void deleteEntry(int id) {

        if (isLocked) {
            throw new IllegalStateException("Diary is locked");
        }

        for (int i = 0; i < entries.size(); i++) {

            if (entries.get(i).getId() == id) {
                entries.remove(i);
                return;
            }
        }
    }

    public Entry findEntryById(int id) {

        if (isLocked) {
            throw new IllegalStateException("Diary is locked");
        }

        for (Entry entry : entries) {

            if (entry.getId() == id) {
                return entry;
            }
        }

        return null;
    }

    public void updateEntry(int id, String title, String body) {

        if (isLocked) {
            throw new IllegalStateException("Diary is locked");
        }

        for (Entry entry : entries) {

            if (entry.getId() == id) {
                entry.setTitle(title);
                entry.setBody(body);
                return;
            }
        }
    }

    public int getNumberOfEntries() {
        return entries.size();
    }

    public String getUsername() {
        return username;
    }
}