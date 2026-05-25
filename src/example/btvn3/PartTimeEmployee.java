package example.btvn3;

public class PartTimeEmployee extends Employee{
    private int workingHours;
    private double hourlyRate;

    public PartTimeEmployee(int id, String name, double hourlyRate, int workingHours) {
        super(name, id);
        this.hourlyRate = hourlyRate;
        this.workingHours = workingHours;
    }

    @Override
    double calculateSalary() {
        return workingHours * hourlyRate;
    }

    @Override
    void showInfo() {
        super.showInfo();
        System.out.println("Type: Part-time");
        System.out.println("Working Hours: " + workingHours);
        System.out.println("Hourly Rate: " + hourlyRate);
    }
}
