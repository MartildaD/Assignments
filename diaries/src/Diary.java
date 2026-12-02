import java.util.ArrayList;
import java.util.List;

public class Diary {

    private String username;
    private String password;
    boolean isLocked;
    private List<Entry> entries;
    int lastEntryId = 1;

    public Diary(String username, String password) {
        this.username = username;
        this.password = password;
        this.isLocked = true;
        this.entries = new ArrayList<>();
    }


    public boolean isLocked() {
        return isLocked;
    }

    public Object getUsername() {
        return username;
    }

    public void unlockDiary(String passwordToCheck) {
        if (password.equals(passwordToCheck)) {
            isLocked = false;
        }
    }
    public void createEntry(String title, String body) {
        if (!isLocked) {
            Entry entry = new Entry(1, title, body);
            entries.add(entry);
        }
    }

    public Entry findEntryById(int id) {
        for (Entry entry : entries) {
            if (entry.getId() == id) {
                return entry;
            }
        }
        return null;
    }

    public void deleteEntry(String title) {
        for (Entry entry : entries) {
            if (entry.getTitle().equals(title)) {
                entries.remove(entry);
                break;
            }
        }
    }

    public int getNumberOfEntries() {
        return entries.size();
    }



}
