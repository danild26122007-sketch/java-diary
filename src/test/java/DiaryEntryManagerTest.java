import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import java.util.ArrayList;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

public class DiaryEntryManagerTest {

    @Test
    void sumTime_addsMinutesOfAllEntries() {
        ArrayList<DiaryEntry> entries = new ArrayList<>();
        entries.add(new DiaryEntry(1, LocalDate.of(2026, 12, 1), 30, "first"));
        entries.add(new DiaryEntry(2, LocalDate.of(2026, 12, 2), 45, "second"));

        int result = DiaryEntryManager.sumTime(entries);

        assertEquals(75, result);
    }

    @Test
    void sumTime_empty_returnZero() {
        ArrayList<DiaryEntry> entries = new ArrayList<>();

        int result = DiaryEntryManager.sumTime(entries);

        assertEquals(0, result);
    }

    @Test
    void getNextDiaryEntryId_skippedId_returnMaxIdPlusOne() {
        ArrayList<DiaryEntry> entries = new ArrayList<>();

        entries.add(new DiaryEntry(1, LocalDate.of(2026, 12, 1), 30, "first"));
        entries.add(new DiaryEntry(4, LocalDate.of(2025, 11, 5), 34, "second"));

        int result = DiaryEntryManager.getNextDiaryEntryId(entries);

        assertEquals(5, result);
    }

    @Test
    void toFileLine_entry_fileLineFormat() {
        DiaryEntry entry = (new DiaryEntry(1, LocalDate.of(2026, 12, 1), 30, "first"));
        String result = entry.toFileLine();

        assertEquals("1;2026-12-01;30;first", result);
    }

    @Test
    void getNextDiaryEntryId_Emtpylist_returnOne() {
        ArrayList<DiaryEntry> entries = new ArrayList<>();

        int result = DiaryEntryManager.getNextDiaryEntryId(entries);

        assertEquals(1, result);
    }

    @Test
    void saveAndLoad_keepsAllFields(@TempDir Path tempDir) {
        Path file = tempDir.resolve("diary-test.txt");

        ArrayList<DiaryEntry> entries = new ArrayList<>();
        
        entries.add(new DiaryEntry(1, LocalDate.of(2026, 12, 1), 30, "first"));
        entries.add(new DiaryEntry(4, LocalDate.of(2025, 11, 5), 34, "second"));

        DiaryEntryManager.saveDiaryEntrysToFile(entries, file);

        
        ArrayList<DiaryEntry> loaded = DiaryEntryManager.loadDiaryEntrys(file);

        assertEquals(entries.size(), loaded.size());
        for (int i = 0; i < entries.size(); i++) {
            DiaryEntry originalDiary = entries.get(i);
            DiaryEntry loadedDiary = entries.get(i);

            assertEquals(originalDiary.getId(), loadedDiary.getId());
            assertEquals(originalDiary.getDate(), loadedDiary.getDate());
            assertEquals(originalDiary.getTime(), loadedDiary.getTime());
            assertEquals(originalDiary.getText(), loadedDiary.getText());
        }
    }
}