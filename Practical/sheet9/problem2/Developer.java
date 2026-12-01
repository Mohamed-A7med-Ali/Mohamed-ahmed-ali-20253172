
public class Developer extends Employee {
    private String programmingLanguage;

    public Developer(String name, double baseSalary,
                     String programmingLanguage) {
        super(name, baseSalary);
        this.programmingLanguage = programmingLanguage;
    }

    @Override
    public double calculatePay() {
        return baseSalary * 1.10;
    }

    @Override
    public String getDetails() {
        return "Developer: " + name +
               " | Language: " + programmingLanguage +
               " | Total Pay: $" + calculatePay();
    }

    public String getProgrammingLanguage() {
        return programmingLanguage;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (!(o instanceof Developer))
            return false;

        Developer d = (Developer) o;

        return programmingLanguage.equals(d.programmingLanguage)
                && baseSalary == d.baseSalary;
    }
}
