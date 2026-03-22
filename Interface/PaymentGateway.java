public class PaymentGateway {

    public static void main(String[] args) {

        PaymentProcessor paypal = new PayPal();
        PaymentProcessor stripe = new Stripe();

        paypal.processPayment(1000);
        paypal.refund(200);

        stripe.processPayment(2000);
        stripe.refund(500);
    }
}

interface PaymentProcessor {

    void processPayment(double amount);

    default void refund(double amount) {
        System.out.println("Default refund of: " + amount);
    }
}

class PayPal implements PaymentProcessor {

    public void processPayment(double amount) {
        System.out.println("PayPal payment: " + amount);
    }
}

class Stripe implements PaymentProcessor {

    public void processPayment(double amount) {
        System.out.println("Stripe payment: " + amount);
    }

    public void refund(double amount) {
        System.out.println("Stripe refund: " + amount);
    }
}