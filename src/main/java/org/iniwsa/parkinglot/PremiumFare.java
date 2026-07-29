package org.iniwsa.parkinglot;

public class PremiumFare implements PaymentFare{
    String slotType;
    double fare;
    int duration;
    @Override
    public void calculateFare(int duration, double fare, String slotType) {

    }
}
