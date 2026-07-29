package org.iniwsa.youtube_observer;

public interface Observer {
    void subscriberChannel(Subject channel);
    void pushNotification(String titleOfVideo);
}
