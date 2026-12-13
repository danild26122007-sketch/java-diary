import java.time.LocalDate;
import java.util.Objects;

public class DiaryEntry {

    private int id;
    private LocalDate date;
    private int minutes;
    private String text;

    public DiaryEntry(int id,LocalDate date, int minutes, String text) {
        this.id = id;
        this.date = date;
        this.minutes = minutes;
        this.text = text;
    }

    public int getId() { return id;}

    public LocalDate getDate() { return date;}

    public int getTime() { return minutes;}

    public void setTime(int minutes) {
        if(minutes < 0) {
            return;
        }
        this.minutes = minutes;
    }

    public String getText() { return text;}
    
    public void setText(String text) {
    this.text = text;
    }
    
    @Override
    public String toString() {
        return id + ". " + date + "; " + minutes  + "; " + text + "." ;
    }

    public String toFileLine() {
        return id + ";" +  date + ";" + minutes + ";" + text;
    }

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;
        DiaryEntry other = (DiaryEntry) o;
        return id == other.id && date.equals(other.date) && minutes == other.minutes && text.equals(other.text);
    }

    @Override
    public int hashCode(){
       return Objects.hash(id, date, minutes, text);
    }

   
}