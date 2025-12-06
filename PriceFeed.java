package edu.io;

import javax.xml.crypto.Data;
import java.util.Random;

public class PriceFeed {
    public final Publisher publisher =  new Publisher();
    public Random random = new Random();

    public double getPrice(){
        double price = random.nextDouble()*7;

    return price;
    }



    public void go(){
        while (true){
            try{
                double price = getPrice();
                DataPack dp = new DataPack(price, System.currentTimeMillis());
                Thread.sleep(2000);
            }catch(InterruptedException e){
                throw new RuntimeException(e);
            }

        }
    }




}
