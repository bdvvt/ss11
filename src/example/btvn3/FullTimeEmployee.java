package example.btvn3;

public class FullTimeEmployee extends Employee implements BonusEligible{
    private double baseSalary;

    public FullTimeEmployee(int id, String name, double baseSalary) {
        super(name, id);
        this.baseSalary = baseSalary;
    }

    @Override
    double calculateSalary() {
        return baseSalary;
    }

    @Override
    public double calculateBonus() {
        return baseSalary * 0.10;
    }

    @Override
    void showInfo() {
        super.showInfo();
        System.out.println("Type: Full-time");
        System.out.println("Base Salary: " + baseSalary);
    }
}
