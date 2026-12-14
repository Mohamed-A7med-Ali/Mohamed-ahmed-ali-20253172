import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        Employee[] employees = {
            new Employee("Ahmed", 101, 5000),
            new Employee("Mohamed", 102, 3000),
            new Employee("Ali", 103, 4000)
        };

        System.out.println("Before Sorting:");

        for (Employee e : employees) {
            e.display();
            System.out.println();
        }

        Arrays.sort(employees);

        System.out.println("After Sorting:");

        for (Employee e : employees) {
            e.display();
            System.out.println();
        }
    }
}