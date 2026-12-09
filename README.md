1. A **Diary** for tracking daily tasks with tracking time what was spent



2. **Functions**: add, delete, edit, sum of all time that was spent, save to file



3. **Requirements:** JDK 11 or newer (developed on Java 25). Check with `java -version` and `javac -version`.

From the project folder:

```
javac -encoding UTF-8 DiaryEntry.java DiaryEntryManager.java
java DiaryEntryManager
```

**Windows note:** to type Cyrillic in the console, run `chcp 65001` in the same terminal before starting the program.

4. **Format of the file**: id;date;minutes;text. The program stores entries in `diary.txt` in the folder it is run from. The file is created on the first save. It is listed in `.gitignore`, so personal entries are not committed. 



5. This project created to study how works files lists and methods on java