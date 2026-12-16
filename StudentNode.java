// Class to store student data: name, classes attended, and explanations for absences.
class StudentNode {
    String name;
    int classesAttended;
    String explanations;

    StudentNode(String name) {
        this.name = name;
        this.classesAttended = 0;
        this.explanations = "";
    }
}
