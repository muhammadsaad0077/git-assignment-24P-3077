
public class Student {
    String name;
    String rollNo;
    double marks;

    public Student(String name, String rollNo, double marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    public double average() {
        return marks;
    }

    public String grade() {

        if (marks >= 85) {
            return "A";
        }
        else if (marks >= 80) {
            return "B";
        }
        else if (marks >= 70) {
            return "C";
        }
        else {
            return "F";
        }
    }
}
