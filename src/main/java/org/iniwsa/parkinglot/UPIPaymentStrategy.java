package org.iniwsa.parkinglot;

public class UPIPaymentStrategy implements PaymentStrategy {
    @Override
    public void pay(int amount) {
        System.out.println("Paid through UPI: "+amount);
    }
}
