public class GradeTracker {
    public static void main(String[] args) {

        Student s1 = new Student("Hamza", "101", 85);
        Student s2 = new Student("Saad", "102", 95);
        Student s3 = new Student("Ali", "103", 75);

        System.out.println(s1.name + ": " + s1.average());
        System.out.println(s2.name + ": " + s2.average());
        System.out.println(s3.name + ": " + s3.average());
    }
}
