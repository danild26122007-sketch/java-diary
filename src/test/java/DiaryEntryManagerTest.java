import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.ArrayList;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Map;
import java.util.Optional;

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
        //entries.add(new DiaryEntry(5, LocalDate.of(2024, 10, 5), 34, "third"));
        
        ArrayList<DiaryEntry> loaded = DiaryEntryManager.loadDiaryEntrys(file); 
        assertEquals(entries.size(), loaded.size());
        assertEquals(entries, loaded);
        /* for (int i = 0; i < entries.size(); i++) {
             DiaryEntry originalDiary = entries.get(i);
            DiaryEntry loadedDiary = loaded.get(i);

            assertEquals(originalDiary.getId(), loadedDiary.getId());
            assertEquals(originalDiary.getDate(), loadedDiary.getDate());
            assertEquals(originalDiary.getTime(), loadedDiary.getTime());
            assertEquals(originalDiary.getText(), loadedDiary.getText()); 
        } */
    }
    
    @Test 
    void testHashSet(){

    DiaryEntry a = new DiaryEntry(1, LocalDate.of(2026, 12, 1), 30, "first");
    DiaryEntry b = new DiaryEntry(1, LocalDate.of(2026, 12, 1), 30, "first");

    HashSet<DiaryEntry> set = new HashSet<>();

    set.add(a);
    assertTrue(set.contains(b));
    }

    @Test 
    void sort(){

        ArrayList<DiaryEntry> entries = new ArrayList<>();
        entries.add(new DiaryEntry(1, LocalDate.of(2026, 12, 6), 30, "first"));
        entries.add(new DiaryEntry(3, LocalDate.of(2024, 12, 4), 33, "third"));
        entries.add(new DiaryEntry(2, LocalDate.of(2025, 12, 5), 59, "second"));

        ArrayList<DiaryEntry> sortedEntriesTrue = new ArrayList<>();
       
        sortedEntriesTrue.add(new DiaryEntry(1, LocalDate.of(2026, 12, 6), 30, "first"));
        sortedEntriesTrue.add(new DiaryEntry(2, LocalDate.of(2025, 12, 5), 59, "second"));
        sortedEntriesTrue.add(new DiaryEntry(3, LocalDate.of(2024, 12, 4), 33, "third"));


        ArrayList<DiaryEntry> sortedEntries = DiaryEntryManager.sortedEntriesByDate(entries);
        assertEquals(sortedEntries, sortedEntriesTrue);
        }
    @Test
    void filterByDate_threeDates_twoReturns(){
        ArrayList<DiaryEntry> entries = new ArrayList<>();
        entries.add(new DiaryEntry(1, LocalDate.of(2026, 12, 6), 30, "first"));
        entries.add(new DiaryEntry(2, LocalDate.of(2024, 12, 4), 33, "second"));
        entries.add(new DiaryEntry(3, LocalDate.of(2026, 12, 6), 59, "third"));

        ArrayList<DiaryEntry> entriesFilterResult = new ArrayList<>();
        entriesFilterResult.add(new DiaryEntry(1, LocalDate.of(2026, 12, 6), 30, "first"));
        entriesFilterResult.add(new DiaryEntry(3, LocalDate.of(2026, 12, 6), 59, "third"));

        String dateString = "2026-12-06";
        LocalDate date = LocalDate.parse(dateString);
        ArrayList<DiaryEntry> entriesByDate = DiaryEntryManager.filterByDate(entries, date);

        assertEquals(entriesByDate, entriesFilterResult);
    }

    @Test
    void filterByDate_noEntriesByDate_emptyList(){
        ArrayList<DiaryEntry> entries = new ArrayList<>();
        entries.add(new DiaryEntry(1, LocalDate.of(2026, 12, 6), 30, "first"));
        entries.add(new DiaryEntry(2, LocalDate.of(2024, 12, 4), 33, "second"));
        entries.add(new DiaryEntry(3, LocalDate.of(2026, 12, 6), 59, "third"));

        String dateString = "2020-12-06";
        LocalDate date = LocalDate.parse(dateString);
        ArrayList<DiaryEntry> entriesByDate = DiaryEntryManager.filterByDate(entries, date);

        assertTrue(entriesByDate.isEmpty());
    }

    @Test 
    void sumTimeByDate_threeEntries_twoDays(){
        ArrayList<DiaryEntry> entries = new ArrayList<>();
        entries.add(new DiaryEntry(1, LocalDate.of(2026, 12, 6), 30, "first"));
        entries.add(new DiaryEntry(2, LocalDate.of(2024, 12, 4), 33, "second"));
        entries.add(new DiaryEntry(3, LocalDate.of(2026, 12, 6), 59, "third"));


        String dateString = "2026-12-06";
        LocalDate date = LocalDate.parse(dateString);
        Map <LocalDate, Integer> timeByDate = DiaryEntryManager.sumTimeByDate(entries);
        assertEquals(89, timeByDate.get(date));
        assertEquals(33, timeByDate.get(LocalDate.of(2024, 12, 4)));
        assertEquals(2, timeByDate.size());
    }
    @Test
    void maxProductiveDay_threeEntries_maxTimeEntry(){
        ArrayList<DiaryEntry> entries = new ArrayList<>();
        entries.add(new DiaryEntry(1, LocalDate.of(2026, 12, 6), 30, "first"));
        entries.add(new DiaryEntry(2, LocalDate.of(2024, 12, 4), 33, "second"));
        entries.add(new DiaryEntry(3, LocalDate.of(2026, 12, 6), 59, "third"));

        Map <LocalDate, Integer> tableDaysTime = DiaryEntryManager.sumTimeByDate(entries);

        Optional<Map.Entry<LocalDate, Integer>> maxProdDay = DiaryEntryManager.maxProductiveDay(tableDaysTime);

        assertTrue(maxProdDay.isPresent());

        Map.Entry<LocalDate, Integer> mapMaxProdDay= maxProdDay.get();
        Map.Entry<LocalDate, Integer> expected = Map.entry(LocalDate.of(2026, 12, 6), 89);      
        assertEquals(mapMaxProdDay, expected);

    }
    @Test
     void maxProductiveDay_emptyList_emptyOptional(){
        ArrayList<DiaryEntry> entries = new ArrayList<>();
        
         Map <LocalDate, Integer> tableDaysTime = DiaryEntryManager.sumTimeByDate(entries);

        Optional<Map.Entry<LocalDate, Integer>> maxProdDay = DiaryEntryManager.maxProductiveDay(tableDaysTime);
        assertTrue(maxProdDay.isEmpty());
     }
}