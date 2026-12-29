public class ProfessionalFootballer extends Footballer {
    private double salary;

    public ProfessionalFootballer(String name, int age, double rating,
                                  int wins, int losses, Coach coach,
                                  int goals, double salary) {
        super(name, age, rating, wins, losses, coach, goals);

        if (salary < 0) {
            throw new IllegalArgumentException("Invalid salary");
        } else {
            this.salary = salary;
        }
    }

    public double getSalary() {
        return salary;
    }

    public void increaseSalary(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid amount");
        } else {
            salary += amount;
        }
    }

    @Override
    public String describe() {
        return super.describe() + ", Professional";
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nSalary: " + salary;
    }
}