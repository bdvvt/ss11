package example.btvn2;

public class CashPayment extends Payment{
    public CashPayment(double amount) {
        super(amount);
    }

    @Override
    void pay() {
        System.out.println("Thanh toan bang tien mat");
    }


}
