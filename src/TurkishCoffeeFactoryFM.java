public class TurkishCoffeeFactoryFM extends DrinkFactory {
    @Override
    public Drink create() {
        return new TurkishCoffee();
    }
}
