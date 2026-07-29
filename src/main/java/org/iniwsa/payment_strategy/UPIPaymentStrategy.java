package org.iniwsa.payment_strategy;

public class UPIPaymentStrategy implements PaymentStrategy{
    @Override
    public void pay(int amount) {
        System.out.println("Paid through UPI: "+amount);
    }
}
