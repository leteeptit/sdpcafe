public class EspressoFactory extends DrinkFactory {
    @Override
    public Drink create() {
        return new Espresso();
    }
}
