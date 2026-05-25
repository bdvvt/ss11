package example.btvn2;

public class EWalletPayment extends Payment implements Refundable{
    public EWalletPayment(double amount) {
        super(amount);
    }

    @Override
    void pay() {
        System.out.println("Thanh toan bang vi dien tu");

    }

    @Override
    public void refund() {
        System.out.println("Hoan tien qua vi dien tu");
    }
}
