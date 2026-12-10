import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import java.util.ArrayList;

import org.junit.jupiter.api.Test;

public class DiaryEntryManagerTest {

    @Test
    void sumTime_addsMinutesOfAllEntries() {
        ArrayList<DiaryEntry> entries = new ArrayList<>();
        entries.add(new DiaryEntry(1, LocalDate.of(2026, 12, 1), 30, "first"));
        entries.add(new DiaryEntry(2, LocalDate.of(2026, 12, 2), 45, "second"));

        int result = DiaryEntryManager.sumTime(entries);

        assertEquals(75, result);
    }
}