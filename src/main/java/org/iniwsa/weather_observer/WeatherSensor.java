package org.iniwsa.weather_observer;

import java.util.ArrayList;
import java.util.List;

public class WeatherSensor implements Subject {
    private List<Observer> observers=new ArrayList<>();
    private Integer temperature;
    private Double humidity;

    @Override
    public void updateTemperature(Integer temperature){
        this.temperature=temperature;
        notifyObservers(temperature);
    }
    @Override
    public void updateHumidity(Double humidity){
        this.humidity=humidity;
        notifyObservers(humidity);
    }
    @Override
    public void updateTemperatureAndHumidity(Integer temperature, Double humidity){
        this.temperature=temperature;
        this.humidity=humidity;
        notifyObservers(temperature, humidity);
    }
    @Override
    public void subscribe(Observer observer){
        this.observers.add(observer);
    }
    @Override
    public void unsubscribe(Observer observer){
        this.observers.remove(observer);
    }
    @Override
    public void notifyObservers(Integer temperature){
        for (Observer observer:observers){
            observer.pushNotification(temperature);
        }
    }
    @Override
    public void notifyObservers(Double humidity){
        for (Observer observer:observers){
            observer.pushNotification(humidity);
        }
    }
    @Override
    public void notifyObservers(Integer temperature, Double humidity){
        for (Observer observer:observers){
            observer.pushNotification(temperature, humidity);
        }
    }
    public List<Observer> getObservers() {
        return observers;
    }

    public Integer getTemperature() {
        return temperature;
    }

    public Double getHumidity() {
        return humidity;
    }

}
