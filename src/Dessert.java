public interface Dessert {
    String name();
    default void serve() {
        System.out.println("Serving dessert: " + name());
    }
}
