package org.iniwsa.parkinglot;

public class HourlyFare implements PaymentFare{
    String slotType;
    double fare;
    int duration;
    @Override
    public void calculateFare(int duration, double fare, String slotType) {

    }
}
