public class ItalianCafeFactory implements CafeFactory {
    @Override
    public Drink createDrink() {
        return new Espresso();
    }

    @Override
    public Dessert createDessert() {
        return new Tiramisu();
    }
}
