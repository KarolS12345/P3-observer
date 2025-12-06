package edu.io;

import java.util.ArrayList;
import java.util.List;

public class Publisher {
    List<Subscriber> subs =  new ArrayList<>();


    public void subscribe(Subscriber subscriber){
        if (!subs.contains(subscriber) && subscriber != null) {
            subs.add(subscriber);
        }
    }

    public void unsubscribe(Subscriber subscriber){
        subs.remove(subscriber);
    }

    public void publish(Object data){
        for (Subscriber subscriber : subs) {
            subscriber.update(data);
        }
    }

}
