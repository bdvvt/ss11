package example.btvn3;

public abstract class Employee {
    protected int id;
    protected  String name;

    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }
    abstract double calculateSalary();
    void showInfo(){
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    };
}
