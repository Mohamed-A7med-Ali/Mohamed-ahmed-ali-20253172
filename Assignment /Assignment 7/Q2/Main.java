
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int n = input.nextInt();
        input.nextLine();

        Employee[] employees = new Employee[n];

        for (int i = 0; i < n; i++) {

            System.out.println("Employee " + (i + 1));

            System.out.print("Enter name: ");
            String name = input.nextLine();

            System.out.print("Enter ID: ");
            String id = input.nextLine();

            System.out.print("Enter salary: ");
            double salary = input.nextDouble();
            input.nextLine();

            employees[i] = new Employee(name, id, salary);
        }

        System.out.print("Enter employee number to increase salary: ");
        int index = input.nextInt();

        System.out.print("Enter percentage: ");
        double percentage = input.nextDouble();

        employees[index - 1].increaseSalary(percentage);

        for (int i = 0; i < n; i++) {

            System.out.println("\nEmployee " + (i + 1));
            System.out.println("Name: " + employees[i].getEmployeeName());
            System.out.println("ID: " + employees[i].getEmployeeID());
            System.out.println("Salary: " + employees[i].getSalary());
            System.out.println("High Salary: " + employees[i].isHighSalary());
        }
    }
}
