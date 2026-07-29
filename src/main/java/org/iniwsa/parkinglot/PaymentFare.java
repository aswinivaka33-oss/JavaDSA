package org.iniwsa.parkinglot;

public interface PaymentFare {
    abstract void calculateFare(int duration, double fare, String slotType);
}
