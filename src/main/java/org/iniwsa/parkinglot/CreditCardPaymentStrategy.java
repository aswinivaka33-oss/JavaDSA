package org.iniwsa.parkinglot;

public class CreditCardPaymentStrategy implements PaymentStrategy {

    @Override
    public void pay(int amount) {
        System.out.println("Paid through Credit card: "+amount);
    }
}
