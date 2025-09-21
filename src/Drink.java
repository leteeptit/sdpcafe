public interface Drink {
    String name();
    default void serve() {
        System.out.println("Serving: " + name());
    }
}
