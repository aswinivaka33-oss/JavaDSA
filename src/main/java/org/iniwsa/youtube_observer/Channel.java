package org.iniwsa.youtube_observer;

import java.util.ArrayList;
import java.util.List;

public class Channel implements Subject {
    private final List<Observer> subscribers=new ArrayList<>();
    private final String channelName;
    private String titleOfVideo;
    public Channel(String channelName){
        this.channelName=channelName;
    }
    @Override
    public void subscribe(Observer subscriber){
        subscribers.add(subscriber);
    }
    @Override
    public void unsubscribe(Observer subscriber){
        subscribers.remove(subscriber);
    }
    @Override
    public void upload(String videoName){
        this.titleOfVideo=videoName;
    }
    @Override
    public void notifySubscribers(){
        for (Observer subscriber:subscribers){
            subscriber.pushNotification(titleOfVideo);
        }
    }
    public List<Observer> getSubscribers() {
        return subscribers;
    }

    public String getChannelName() {
        return channelName;
    }

    public String getTitleOfVideo() {
        return titleOfVideo;
    }
}
