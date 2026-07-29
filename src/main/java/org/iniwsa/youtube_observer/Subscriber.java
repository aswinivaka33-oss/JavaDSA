package org.iniwsa.youtube_observer;

public class Subscriber implements Observer {
    private String name;
    private Subject channel;
    public Subscriber(String name){
        this.name=name;
    }
    @Override
    public void subscriberChannel(Subject channel){
        this.channel=channel;
    }
    @Override
    public void pushNotification(String titleOfVideo){
        System.out.println("Hello "+name+"!,"+channel.getChannelName()+" Have uploaded new video "+titleOfVideo+" chechout!!!");
    }
    public String getName() {
        return name;
    }

    public Subject getChannel() {
        return channel;
    }
}
