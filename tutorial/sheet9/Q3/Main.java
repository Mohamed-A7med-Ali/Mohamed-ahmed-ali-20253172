
public class Main {
    public static void main(String[] args) {

        Manager m = new Manager("Ahmed", 15000, "IT");

        Employee e = m;

        e.displayInfo();

        if (e instanceof Manager) {
            Manager manager = (Manager) e;

            System.out.println("Manager Department: "
                    + manager.getDepartment());
        }
    }
}
