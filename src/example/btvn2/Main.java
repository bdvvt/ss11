package example.btvn2;

public class Main {
    public static void main(String[] args) {
        Payment[] payments = {
                new CashPayment(100000),
                new CreditCardPayment(250000),
                new EWalletPayment(500000)
        };
        for (Payment p : payments) {

            p.printAmount();
            p.pay();

            if (p instanceof Refundable) {
                Refundable r = (Refundable) p;
                r.refund();
            }

        }
    }

}
