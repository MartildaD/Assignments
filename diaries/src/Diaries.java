import java.util.ArrayList;
import java.util.List;

public class Diaries {
    private List<Diary> diaries;

    public void add(String username, String password) {
        for (Diary diary : diaries) {
            if (diary.getUsername().equals(username)) {
                throw new IllegalArgumentException("Username already exists");
            }
        }
    }
}
