package example.btvn3;

public class Main {
    public static void main(String[] args) {
        Employee[] employees = {
                new FullTimeEmployee(1, "Nguyen Van A", 15000000),
                new PartTimeEmployee(2, "Tran Thi B", 80, 50000),
                new FullTimeEmployee(3, "Le Van C", 20000000),
                new PartTimeEmployee(4, "Pham Thi D", 60, 70000)
        };
        for (Employee emp : employees) {
            emp.showInfo();
            double salary = emp.calculateSalary();
            System.out.println("salary " + salary);
            if(emp instanceof BonusEligible){
                BonusEligible bonusEmp = (BonusEligible) emp;
                System.out.println("Bonus: " + bonusEmp.calculateBonus());
            } else {
                System.out.println("No Bonus");
            }
        }
    }
}
