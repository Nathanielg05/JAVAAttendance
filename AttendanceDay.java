import java.util.List;
import java.util.ArrayList;

// Class to store information about attendance in a single day.
class AttendanceDay {
    String date;
    List<String> students;

    AttendanceDay(String date, List<String> students) {
        this.date = date;
        this.students = students;
    }
}