package org.iniwsa.weather_observer;

public interface Subject {
    void updateTemperature(Integer temperature);

    void updateHumidity(Double humidity);

    void updateTemperatureAndHumidity(Integer temperature, Double humidity);

    void subscribe(Observer observer);
    void unsubscribe(Observer observer);
    void notifyObservers(Integer temperature);
    void notifyObservers(Double humidity);
    void notifyObservers(Integer temperature, Double humidity);
}
