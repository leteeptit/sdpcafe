public class Main {
    public static void main(String[] args) {
        CafeFactory italian = new ItalianCafeFactory();
        CafeFactory turkish = new TurkishCafeFactory();

        CafeService service = new CafeService();

        System.out.println("=== Italian set ===");
        service.serveSet(italian);

        System.out.println("\n=== Turkish set ===");
        service.serveSet(turkish);

        System.out.println("\n=== Factory Method demo ===");
        DrinkFactory espressoFactory = new EspressoFactory();
        Drink espresso = espressoFactory.create();
        espresso.serve();

        DrinkFactory turkishCoffeeFactory = new TurkishCoffeeFactoryFM();
        Drink turkishCoffee = turkishCoffeeFactory.create();
        turkishCoffee.serve();
    }
}

