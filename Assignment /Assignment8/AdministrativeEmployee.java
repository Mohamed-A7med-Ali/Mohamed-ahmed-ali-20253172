
public class AdministrativeEmployee extends Employee {

    private String department;
    private int workingHours;

    public AdministrativeEmployee(int employeeId, String name, double basicSalary,
                                   String department, int workingHours) {

        super(employeeId, name, basicSalary);
        this.department = department;
        this.workingHours = workingHours;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getWorkingHours() {
        return workingHours;
    }

    public void setWorkingHours(int workingHours) {
        this.workingHours = workingHours;
    }

    @Override
    public double calculateSalary() {
        return getBasicSalary() + (workingHours * 50);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Department: " + department);
        System.out.println("Working Hours: " + workingHours);
    }

    @Override
    public String toString() {
        return super.toString() +
               ", Department: " + department +
               ", Working Hours: " + workingHours;
    }
}
