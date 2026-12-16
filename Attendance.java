import java.io.*;
import java.util.*;

 // Class to manage student attendance records and explanations.

public class Attendance {

    // PriorityQueue to sort students by attendance
    PriorityQueue<StudentNode> studentQueue = new PriorityQueue<>(
        (a, b) -> Integer.compare(b.classesAttended, a.classesAttended) // Max heap
    );

    // List to store the attendance data by day
    List<AttendanceDay> attendanceDays = new ArrayList<>();

    
    // Reads the attendance file and stores the data in attendanceDay list
    public void readAttendanceFile() {
        FileProcessor fp = new FileProcessor("input.txt");
        fp.openFileR();
        while (fp.hasNextLine()) {
            String line = fp.readLine();
            if (line != null && !line.trim().isEmpty()) {
                String[] parts = line.split(",");
                String date = parts[0];
                List<String> students = Arrays.asList(Arrays.copyOfRange(parts, 1, parts.length));
                insertDay(date, students);
            }
        }
        fp.closeFileR();
    }

    // Inserts a day and its students into the attendanceDays list
    private void insertDay(String date, List<String> students) {
        attendanceDays.add(new AttendanceDay(date, students));
    }

   
    // Prints the attendance list
    public void printAttendanceList() {
        for (AttendanceDay day : attendanceDays) {
            System.out.println("Date: " + day.date + " | Students: " + day.students);
        }
    }

    //Creates the student list based on the attendanceDays list and updates the classes attended
    public void createStudentList() {
        Map<String, StudentNode> studentMap = new HashMap<>();

        for (AttendanceDay day : attendanceDays) {
            for (String studentName : day.students) {
                studentMap.putIfAbsent(studentName, new StudentNode(studentName));
                studentMap.get(studentName).classesAttended++;
            }
        }

        // Add all students to the priority queue based on attendance count
        studentQueue.addAll(studentMap.values());
    }

    //Prints the sorted student list
    public void printStudentList() {
        // Create a copy of the heap to avoid changing the original while printing
        PriorityQueue<StudentNode> tempQueue = new PriorityQueue<>(studentQueue);
        while (!tempQueue.isEmpty()) {
            StudentNode student = tempQueue.poll();
            System.out.println("Name: " + student.name + " | Classes Attended: " + student.classesAttended
                    + " | Explanations: " + student.explanations);
        }
    }

    // adds the explanation to the attendance
    public void updateStudentList(String filename) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(filename));
        String line;
        List<StudentNode> tempList = new ArrayList<>(studentQueue);//edits the heap as a list 

        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",");
            String name = parts[0];
            String date = parts[1];
            String explanation = parts[2];

            for (StudentNode student : tempList) {
                if (student.name.equals(name)) {
                    student.classesAttended++;
                    student.explanations += date + ": " + explanation + " | ";  // Adds explanation
                    break;
                }
            }
        }

        reader.close();

        // Rebuild the heap with the updated students
        studentQueue.clear();
        studentQueue.addAll(tempList);
    }

    // Writes the student list to a file, including names, attendance counts, and explanations.
    public void writeStudentListToFile(String filename) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(filename));
        PriorityQueue<StudentNode> tempQueue = new PriorityQueue<>(studentQueue);
        while (!tempQueue.isEmpty()) {
            StudentNode student = tempQueue.poll();
            writer.write(student.name + "," + student.classesAttended + "," + student.explanations + "\n");
        }
        writer.close();
    }
}