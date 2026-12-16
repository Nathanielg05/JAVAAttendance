public class Main {
    public static void main(String[] args) {
        Attendance attendance = new Attendance();
        
        // Read from input.txt and create attendance list
        attendance.readAttendanceFile();
        System.out.println("=== Attendance List ===");
        attendance.printAttendanceList();

        // create the student list from attendance
        attendance.createStudentList();
        System.out.println("\n=== Student List (before updates) ===");
        attendance.printStudentList();

        // update the lists from input2.txt
        try {
            attendance.updateStudentList("input2.txt");
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("\n=== Student List (after updates) ===");
        attendance.printStudentList();

        // Write and save the final student list to a file 
        try {
            attendance.writeStudentListToFile("output.txt");
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("\n Data written to output.txt");
    }
}
