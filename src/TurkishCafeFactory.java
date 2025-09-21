public class TurkishCafeFactory implements CafeFactory {
    @Override
    public Drink createDrink() {
        return new TurkishCoffee();
    }

    @Override
    public Dessert createDessert() {
        return new Baklava();
    }
}
