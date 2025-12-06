package edu.io;


import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.logging.Logger;

public class PriceLog implements Subscriber {

    private final Logger logger = Logger.getLogger(PriceLog.class.getName());

    @Override
    public void update(Object data) {
        if (data instanceof DataPack dp) {
            System.out.printf("PriceLog updated: %.2f%n", dp.price);
            toFile(dp);
        } else if (data instanceof Double d) {
            System.out.printf("PriceLog updated: %.2f%n", d);
            toFile(new DataPack(d, System.currentTimeMillis()));
        }
    }



    public void toFile(DataPack dp) {
        try (PrintWriter writer = new PrintWriter(new FileWriter("price.log", true))) {
            writer.printf("Time: %d, Price: %.4f%n", dp.time, dp.price);
        } catch (IOException e) {
            logger.warning("Error writing to file: " + e.getMessage());
        }

    }

}
