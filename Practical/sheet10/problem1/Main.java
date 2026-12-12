
public class Main {

    public static void main(String[] args) {

        Student s1 = new Student(1, "Ahmed");
        Student s2 = new Student(2, "Mohamed");
        Student s3 = new Student(3, "Ali");
        Student s4 = new Student(4, "Omar");

        s1.displayInfo();
        s2.displayInfo();
        s3.displayInfo();
        s4.displayInfo();

        System.out.println("Total Students: " + Student.getStudentCount());
    }
}
