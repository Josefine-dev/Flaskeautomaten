import models.Bottle;

public class Producer implements Runnable {
    private final Buffer sharedBuffer;
    private int beerCounter = 1;
    private int sodaCounter = 1;

    public Producer(Buffer buffer) {
        this.sharedBuffer = buffer;
    }

    @Override
    public void run() {

        while (true) {
            try {
                double random = Math.random();
                Bottle bottle;

                //50% chance for at det er øl eller sodavand der laves
                if (random < 0.5) {
                    bottle = new Bottle("Øl", beerCounter++);
                } else {
                    bottle = new Bottle("Sodavand", sodaCounter++);
                }

                //Tjek om Producer laver Bottle
                System.out.println("Producer lavede: " + bottle);

                sharedBuffer.put(bottle); //Ligger Bottle ind i queue

                Thread.sleep((int) (Math.random() * 5000)); //Venter mellem 0 og 5 sekunder med at producere


            } catch (InterruptedException ie) {
                break;
            }
        }
    }
}
