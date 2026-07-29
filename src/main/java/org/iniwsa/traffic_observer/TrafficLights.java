package org.iniwsa.traffic_observer;

import java.util.ArrayList;
import java.util.List;

public class TrafficLights implements Subject {
    List<Observer> observers=new ArrayList<>();
    private String colour;

}
