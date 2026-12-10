## Diary
A **Diary** for tracking daily tasks with tracking the time spent



## Functions 
**Functions**: add, delete, edit, sum of all time that was spent, save to file



## Requirements
**JDK 21**. Check with `java -version` and `javac -version`. **Maven 3.9** or newer check whith 'mvn -v'

From the project folder:

```
javac -encoding UTF-8 DiaryEntry.java DiaryEntryManager.java
java DiaryEntryManager
```

```
mvn compile
java -cp target/classes DiaryEntryManager
```

**Windows note:** to type Cyrillic in the console, run `chcp 65001` in the same terminal before starting the program.

## Data File
**Format of the file**: id;date;minutes;text. The program stores entries in `diary.txt` in the folder it is run from. The file is created on the first save. It is listed in `.gitignore`, so personal entries are not committed. 


## About
This project was created to study files, lists and methods in Java.