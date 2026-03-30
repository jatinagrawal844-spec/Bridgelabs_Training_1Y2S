package Interfaces.DigitalPaymentInterface;

public class Runner {
    public static void main(String[] args) {

        Payment p1 = new UPI();
        Payment p2 = new CreditCard();
        Payment p3 = new Wallet();

        Payment[] payments = {p1, p2, p3};

        double amount = 1000.0;

        for (Payment p : payments) {
            p.pay(amount);
            System.out.println("----------------------");
        }
    }
}
