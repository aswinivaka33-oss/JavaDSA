package org.iniwsa.youtube_observer;

public class Youtube {
    public static void main(String[] args) {
        Observer s1=new Subscriber("Aswini");
        Observer s2=new Subscriber("Sushu");
        Observer s3=new Subscriber("Reddy");
        Observer s4=new Subscriber("Kukka");
        Observer s5=new Subscriber("Pandhi");
        Subject channel=new Channel("Hello Interview");
        s1.subscriberChannel(channel);
        s2.subscriberChannel(channel);
        s3.subscriberChannel(channel);
        s4.subscriberChannel(channel);
        s5.subscriberChannel(channel);
        channel.subscribe(s1);
        channel.subscribe(s2);
        channel.subscribe(s3);
        channel.subscribe(s4);
        channel.subscribe(s5);
        channel.upload("Why you live in this world?");
        channel.notifySubscribers();
    }
}
