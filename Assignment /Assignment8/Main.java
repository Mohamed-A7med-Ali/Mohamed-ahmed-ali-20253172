
public class Main {

    public static void main(String[] args) {

        Lecturer lecturer = new Lecturer(
                101, "Ahmed", 5000, "Computer Science", 3
        );

        AdministrativeEmployee admin = new AdministrativeEmployee(
                102, "Mohamed", 4000, "HR", 160
        );

        System.out.println("Lecturer Information:");
        lecturer.displayInfo();

        System.out.println("Lecturer Salary: " + lecturer.calculateSalary());

        System.out.println("Lecturer Salary with Bonus: "
                + lecturer.calculateSalary(500));

        System.out.println();

        System.out.println("Administrative Employee Information:");
        admin.displayInfo();

        System.out.println("Admin Salary: " + admin.calculateSalary());

        System.out.println("Admin Salary with Bonus: "
                + admin.calculateSalary(500));

        System.out.println();

        System.out.println("Using toString():");
        System.out.println(lecturer);
        System.out.println(admin);

        System.out.println();

        Employee emp = new Lecturer(
                103, "Ali", 6000, "Software Engineering", 2
        );

        System.out.println("Polymorphism:");
        System.out.println("Salary: " + emp.calculateSalary());
    }
}
