public class CafeService {
    public void serveSet(CafeFactory factory) {
        Drink drink = factory.createDrink();
        Dessert dessert = factory.createDessert();
        drink.serve();
        dessert.serve();
    }
}
