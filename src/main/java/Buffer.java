import models.Bottle;

import java.util.LinkedList;
import java.util.Queue;

public class Buffer {
    private final int MAX_AMOUNT;

    private final Queue<Bottle> queue = new LinkedList<>();

    public Buffer(int MAX_AMOUNT) {
        this.MAX_AMOUNT = MAX_AMOUNT;
    }

    public synchronized void put(Bottle bottle) throws InterruptedException {
        //Hvis køen ER FULD så vent
        while (queue.size() == MAX_AMOUNT) {
            wait();
        }

        queue.add(bottle);

        notify();
    }

    public synchronized Bottle get() throws InterruptedException {
        //Hvis køen ER TOM, så vent
        while (queue.isEmpty()) {
            wait();
        }
        Bottle bottle = queue.remove();

        notify();

        return bottle;
    }
}
