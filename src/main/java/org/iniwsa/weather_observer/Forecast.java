package org.iniwsa.weather_observer;

public class Forecast implements Observer {
    private Subject subject;

    @Override
    public void pushNotification(Double humidity) {
        System.out.println("You can see the change in humidity: "+ humidity +" In Forecast");
    }

    @Override
    public void pushNotification(Integer temperature) {
        System.out.println("You can see the change in temperature: "+ temperature +" In Forecast");
    }

    @Override
    public void pushNotification(Integer temperature, Double humidity) {
        System.out.println("You can see the change in temperature and humidity: "+ temperature + " and " + humidity +" In Forecast");
    }

    @Override
    public void subscriberSubject(Subject subject) {
        this.subject=subject;
    }
}
