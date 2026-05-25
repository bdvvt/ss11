package example.btvn2;

public abstract class Payment {
    double amount;

    public Payment(double amount) {
        this.amount = amount;
    }
    abstract void pay();
    public void printAmount(){
        System.out.println("So tien: " + amount);
    }
}
