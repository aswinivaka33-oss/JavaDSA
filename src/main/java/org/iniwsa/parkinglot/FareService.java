package org.iniwsa.parkinglot;

public class FareService {
    private PaymentFare paymentFare;
    public FareService(PaymentFare paymentFare){
        this.paymentFare=paymentFare;
    }
    public void processFare(int duration, double fare, String slot){
        paymentFare.calculateFare(duration,fare,slot);
    }
}
