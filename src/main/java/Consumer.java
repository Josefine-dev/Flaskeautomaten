import models.Bottle;

public class Consumer implements Runnable {
    private final Buffer sharedBuffer;
    private final String name;

    public Consumer(Buffer buffer, String name) {
        this.sharedBuffer = buffer;
        this.name = name;
    }

    @Override
    public void run() {
        while (true) {
            try {
                Bottle bottle = sharedBuffer.get();

                //Tjekker om Consumer henter flasker
                System.out.println(name + " hentede: " + bottle + "\n");

                Thread.sleep((int) (Math.random() * 5000)); //Venter mellem 0 og 5 sekunder med at consume

            } catch (InterruptedException ie) {
                break;
            }
        }
    }
}
