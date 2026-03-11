public class Main {
    public static void main(String[] args) {
        //Opretter de Buffer der skal bruges
        Buffer sharedBuffer = new Buffer(10);
        Buffer beerBuffer = new Buffer(10);
        Buffer sodaBuffer = new Buffer(10);

        //Opretter Producer og Splitter trådene og tildeller deres Buffer
        Thread producer = new Thread(new Producer(sharedBuffer));
        Thread splitter = new Thread(new Splitter(sharedBuffer, beerBuffer, sodaBuffer));

        //Opretter de to typer Consumer tråde
        Thread beerConsumer = new Thread(new Consumer(beerBuffer, "Øl consumer"));
        Thread sodaConsumer = new Thread(new Consumer(sodaBuffer, "Sodavands consumer"));

        producer.start();
        splitter.start();
        beerConsumer.start();
        sodaConsumer.start();
    }
}
