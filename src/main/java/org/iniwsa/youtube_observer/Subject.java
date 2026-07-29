package org.iniwsa.youtube_observer;

public interface Subject {
    void subscribe(Observer subscriber);
    void unsubscribe(Observer subscriber);
    void upload(String videoName);
    void notifySubscribers();
    String getChannelName();
}
