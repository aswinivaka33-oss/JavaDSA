package org.iniwsa.payment_strategy;

public class Client {
    public static void main(String[] args) {
        PaymentStrategy strategy=new UPIPaymentStrategy();
        PaymentService service=new PaymentService(strategy);
        service.processPayment(100);
    }
}
