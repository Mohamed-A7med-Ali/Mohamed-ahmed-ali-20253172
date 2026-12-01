
public class Main {

    public static void processEmployee(Employee emp) {

        System.out.println(emp.getDetails());

        System.out.println("Pay with standard $500 corporate bonus: $"
                + emp.calculatePay(500));

        if (emp instanceof Manager) {
            Manager m = (Manager) emp;

            System.out.println("[Manager Specific Call] Department: "
                    + m.getDepartment());
        }

        if (emp instanceof Developer) {
            Developer d = (Developer) emp;

            System.out.println("[Developer Specific Call] Language: "
                    + d.getProgrammingLanguage());
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Manager managerObj = new Manager(
                "Mohammed", 95000, "IT Operations", 2000);

        Developer devObj = new Developer(
                "Salma", 75000, "Java");

        processEmployee(managerObj);
        processEmployee(devObj);

        Developer emp2 = new Developer(
                "Salma", 75000, "Java");

        Developer emp3 = new Developer(
                "Salma", 75000, "Java");

        System.out.println("Comparing emp2 and emp3:");
        System.out.println("emp2 == emp3 : " + (emp2 == emp3));
        System.out.println("emp2.equals(emp3) : " + emp2.equals(emp3));
    }
}
