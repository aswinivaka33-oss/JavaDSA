package org.iniwsa.weather_observer;

public class Weather {
    public static void main(String[] args) {
        Subject weatherSensor=new WeatherSensor();
        Observer forecast=new Forecast();
        Observer statistics=new Statistics();
        Observer thermometer=new Statistics();
        forecast.subscriberSubject(weatherSensor);
        weatherSensor.subscribe(forecast);
        weatherSensor.subscribe(statistics);
        weatherSensor.updateHumidity(20.0);
    }
}
