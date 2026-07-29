package org.iniwsa.weather_observer;

public interface Observer {
    void pushNotification(Double humidity);
    void pushNotification(Integer temperature);
    void pushNotification(Integer temperature, Double humidity);
    void subscriberSubject(Subject subject);
}
