import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

        public class DiaryTest {
            private Diary diary;
            private Entry entry;

            @Before
            public void setUp() {
                diary = new Diary("John", "john123");
            }

            @Test
            public void testThatADiaryCanBeCreated() {
                assertNotNull(diary);
                assertTrue(diary.isLocked());
            }

            @Test
            public void testThatDiaryCanBeUnlockedWithCorrectPassword() {
                diary.unlockDiary("john123");
                assertFalse(diary.isLocked());
            }

            @Test
            public void testThatDiaryCannotBeUnlockedWithIncorrectPassword() {
                diary.unlockDiary("john111");
                assertTrue(diary.isLocked());
            }

            @Test
            public void testThatEntriesCanBeCreated() {
                diary.unlockDiary("john123");
                diary.createEntry("Monday", "My first entry");
                Entry foundEntry = diary.findEntryById(1);
                assertEquals("Monday", foundEntry.getTitle());
                assertEquals("My first entry", foundEntry.getBody());
            }

            @Test
            public void testThatEntryCannotBeCreatedWhenDiaryIsLocked() {
                diary.createEntry("Monday", "My first entry");
                assertNull(diary.findEntryById(1));
            }

            @Test
            public void testThatEntryCanBeDeleted(){
                diary.unlockDiary("john123");
                diary.createEntry("Monday", "My first entry");
                diary.deleteEntry("Monday");
                assertEquals(0, diary.getNumberOfEntries());

            }

            @Test
            public void testThatEntryCanBeFoundWithId() {
                diary.unlockDiary("john123");
                diary.createEntry("Monday", "My first entry");
                diary.createEntry("Tuesday", "My second entry");
                diary.createEntry("Wednesday", "My third entry");
                assertNotNull(diary.findEntryById(1));
            }
        }


