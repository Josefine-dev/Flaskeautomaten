import models.Bottle;

public class Splitter implements Runnable {
    private final Buffer sharedBuffer;
    private final Buffer beerBuffer;
    private final Buffer sodaBuffer;

    public Splitter(Buffer sharedBuffer, Buffer beerBuffer, Buffer sodaBuffer) {
        this.sharedBuffer = sharedBuffer;
        this.beerBuffer = beerBuffer;
        this.sodaBuffer = sodaBuffer;
    }

    @Override
    public void run() {
        while (true) {
            try {
                //Henter flaske fra fælles Buffer
                Bottle bottle = sharedBuffer.get();

                //Tjekker om Splitter modtager Bottle
                System.out.println("Splitter modtog: " + bottle);

                //Sorterer flaskerne
                if (bottle.getType().equals("Øl")) {
                    beerBuffer.put(bottle);
                    //Tjekker om Splitter sender Bottle afsted til Buffer
                    System.out.println("Splitter sendte til ØL-buffer: " + bottle);
                } else {
                    sodaBuffer.put(bottle);
                    //Tjekker om Splitter sender Bottle afsted til Buffer
                    System.out.println("Splitter sendte til SODAVAND-buffer: " + bottle);
                }

                Thread.sleep((int) (Math.random() * 5000)); //Venter mellem 0 og 5 sekunder med at splitte

            } catch (InterruptedException ie) {
                break;
            }
        }
    }
}
