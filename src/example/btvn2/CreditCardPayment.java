package example.btvn2;

public class CreditCardPayment extends Payment implements Refundable{
    public CreditCardPayment(double amount) {
        super(amount);
    }

    @Override
    public void refund() {
        System.out.println("Hoan tien qua the tin dung");
    }

    @Override
    void pay() {
        System.out.println("Thanh toan bang the tin dung");
    }
}
