package org.iniwsa.payment_strategy;

public class CreditCardPaymentStrategy implements PaymentStrategy{

    @Override
    public void pay(int amount) {
        System.out.println("Paid through Credit card: "+amount);
    }
}
