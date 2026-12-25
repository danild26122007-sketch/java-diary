import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.HashMap;
import java.time.format.DateTimeParseException;
import java.util.Map;
import java.util.Optional;

public class DiaryEntryManager {

    public static void showAllDiaryEntrys(ArrayList<DiaryEntry> entries) {
        for (DiaryEntry entry : entries) {
            System.out.println(entry);

        }
    }

    public static int sumTime(ArrayList<DiaryEntry> entries) {

        int result = entries.stream()
        .mapToInt(DiaryEntry::getTime)
        .sum();
        return result;

    }

    public static void addDiaryEntry(ArrayList<DiaryEntry> entries, Scanner sc) {
        sc.nextLine();

        System.out.print("Enter time in minutes: ");
        int minutes = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter the text of the entry: ");
        String text = sc.nextLine();

        if (text.isBlank()) {
            System.out.print("Enter text");
            return;
        }

        LocalDate date = LocalDate.now();

        entries.add(new DiaryEntry(getNextDiaryEntryId(entries), date, minutes, text));
        System.out.println("Entry is succesfully added");

    }

    public static int getNextDiaryEntryId(ArrayList<DiaryEntry> entries) {

        int maxId = 0;
        for (DiaryEntry entry : entries) {
            if (entry.getId() > maxId) {
                maxId = entry.getId();
            }
        }
        return maxId + 1;
    }

    public static void saveDiaryEntrysToFile(ArrayList<DiaryEntry> entries, Path path) {
        ArrayList<String> lines = new ArrayList<>();
        for (DiaryEntry entry : entries) {
            lines.add(entry.toFileLine());
        }

        try {
            Files.write(path, lines);
            System.out.println("DiaryEntrys saved to file: " + path);
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }

    }

    public static ArrayList<DiaryEntry> loadDiaryEntrys(Path path) {

        ArrayList<DiaryEntry> entries = new ArrayList<>();

        if (!Files.exists(path)) {
            return entries;
        }

        try {
            List<String> lines = Files.readAllLines(path);

            for (String line : lines) {
                String[] parts = line.split(";", 4);
                if (parts.length != 4) {
                    System.out.println("Skipping bad line: " + line);
                    continue;
                }

                int id;
                try {
                    id = Integer.parseInt(parts[0]);
                } catch (NumberFormatException e) {
                    System.out.println("Skipping bad line (invalid id): " + line);
                    continue;
                }
                LocalDate date = LocalDate.parse(parts[1]);
                int minutes = Integer.parseInt(parts[2]);
                String text = parts[3];

                entries.add(new DiaryEntry(id, date, minutes, text));
            }

        } catch (IOException e) {
            System.out.println("Could not load Diary: " + e.getMessage());
        }

        return entries;
    }

    public static void deleteEntry(ArrayList<DiaryEntry>entries, Scanner sc){

        System.out.print("Enter the ID of the record you wish to delete: ");
        int id = sc.nextInt();

        for(int i = 0; i < entries.size(); i ++) {
            if(entries.get(i).getId() == id){
                entries.remove(i);
                System.out.println("Entry with ID " + id + " has been deleted.");
                return;
            }
        }

        System.out.println("Entry with ID " + id + " not found.");
    }

    public static void editEntry(ArrayList<DiaryEntry> entries, Scanner sc) {
        System.out.print("Enter the ID of the record you wish to edit: ");
        int id = sc.nextInt();

        for(DiaryEntry entry : entries) {
            if(entry.getId() == id){
                System.out.print("Enter new time in minutes: ");
                int newMinutes = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter new text of the entry: ");
                String newText = sc.nextLine();

                entry.setTime(newMinutes);
                entry.setText(newText);
                System.out.println("Entry with ID " + id + " has been updated.");
                return;
            }
        }
        System.out.println("Entry with ID " + id + " not found.");
    }

    public static ArrayList<DiaryEntry> sortedEntriesByDate(ArrayList <DiaryEntry> entries) {

        ArrayList<DiaryEntry> sortedEntries = new ArrayList<>(entries);
        sortedEntries.sort(Comparator.comparing(DiaryEntry::getDate).reversed());
        return sortedEntries;
    }

    public static ArrayList<DiaryEntry> filterByDate(ArrayList<DiaryEntry> entries, LocalDate date){

        ArrayList<DiaryEntry> result = entries.stream()
        .filter(entry -> entry.getDate().equals(date))
        .collect(Collectors.toCollection(ArrayList::new));
        
        return result;
    } 

    public static Map<LocalDate, Integer> sumTimeByDate (ArrayList<DiaryEntry> entries){
    
        return
        entries.stream()
       .collect(Collectors.groupingBy(DiaryEntry::getDate, HashMap::new ,Collectors.summingInt(DiaryEntry::getTime)));
        
    }

    public static  Optional<Map.Entry<LocalDate, Integer>> maxProductiveDay (Map <LocalDate, Integer> tableDaysTime){

        return 
        tableDaysTime.entrySet().stream()
        .max((Map.Entry.comparingByValue()));

    }

/*     public static int streakOfDays(ArrayList<DiaryEntry> entries, int streak){
        
        entries.stream()
        

        return streak;
    }

    public static int readStreak(Path pathStreak){
        int streak;

        return streak;
    } */
    
    public static void main(String[] args) {

        Path pathDiary = Path.of("diary.txt");
        Path pathStreak = Path.of("streak.txt");
        /* int streak = readStreak(pathStreak); */
        ArrayList<DiaryEntry> entries = loadDiaryEntrys(pathDiary);
        String dateString;
        try (Scanner sc = new Scanner(System.in)) {
            boolean isRunningInterface = true;
            while (isRunningInterface) {

                System.out.print(
                        """
                        1 - show Diary 
                        2 - show all time 
                        3 - edit entry 
                        4 - delete entry
                        5 - add entry 
                        6 - sorte entries by date
                        7 - get entry by date 
                        8 - get sum of time that was spend on selected date
                        9 - show most productive day 
                        0 - exit 
                        Enter number of function to perform:""" + " ");
                        
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        showAllDiaryEntrys(entries);
                        break;

                    case 2:
                        System.out.println("Total time spent on IT: " +  sumTime(entries) / 60   + " hours " + sumTime(entries) % 60 + " minutes " );
                        break;

                    case 3:
                        editEntry(entries, sc);
                        saveDiaryEntrysToFile(entries, pathDiary);
                        break;

                    case 4:
                        deleteEntry(entries, sc);
                        saveDiaryEntrysToFile(entries, pathDiary);
                        break;

                    case 5:
                        addDiaryEntry(entries, sc);
                        saveDiaryEntrysToFile(entries, pathDiary);
                        break;

                    case 6:
                        ArrayList<DiaryEntry> sortedEntries = sortedEntriesByDate(entries);
                        System.out.println("Sorted entries by date: " );
                        showAllDiaryEntrys(sortedEntries);
                        break;

                    case 7:
                        System.out.print("Enter the date (YYYY-MM-DD) for which you want to see entries: ");
                        
                        dateString = sc.next();
                        

                        try{
                            LocalDate date = LocalDate.parse(dateString);
                            ArrayList<DiaryEntry> entiesByDate = filterByDate(entries, date);
                        
                            if(entiesByDate.isEmpty()){
                                
                                System.out.println("No etris for date: " + date);
                            }
                            else {
                                showAllDiaryEntrys(entiesByDate);
                            }

                        } catch (DateTimeParseException e){
                            System.out.println("Invalid date format " + dateString);
                        }

                        break;

                    case 8:
                        System.out.print("Enter the date (YYYY-MM-DD) for which you want to see spent time: ");
                        dateString = sc.next();
                        LocalDate date = LocalDate.parse(dateString);
                        Map <LocalDate, Integer> timeByDate = sumTimeByDate(entries);
                        
                        Optional <Integer> dateOptional = Optional.ofNullable(timeByDate.get(date));

                        dateOptional.ifPresentOrElse(
                            minutes -> System.out.println("Sum of all spent time in date: " + date + " is: " + minutes / 60 + " hours " + minutes % 60 + " minutes "),
                            () ->  System.out.println("No info of spent time on this date")
                        );

/*                         for(Map.Entry <LocalDate, Integer> e : timeByDate.entrySet()){
                            System.out.println(e.getKey() + " " +  e.getValue());
                        }  */
                       //Output of dates and time of entries realized with HashMap

                        break;
                    case 9:
                        Map <LocalDate, Integer> tableDaysTime = sumTimeByDate(entries);
                        Optional<Map.Entry<LocalDate, Integer>> maxProdDay = maxProductiveDay(tableDaysTime);

                        if(maxProdDay.isEmpty()){
                            System.out.println("Max value not found");

                        } else {
                            Map.Entry<LocalDate, Integer> mapMaxProdDay= maxProdDay.get();
                            System.out.println(" The most productive day is: " + mapMaxProdDay.getKey() + "\n" + "Time that was spent in this date is: " + mapMaxProdDay.getValue() / 60 + " hours " + mapMaxProdDay.getValue() % 60 + " minutes ") ;
                            
                        }
        
                        break;
                    
                    case 0:
                        saveDiaryEntrysToFile(entries, pathDiary);
                        System.out.println("Exit...");
                        isRunningInterface = false;
                        break;

                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            }
        }
    }
}
