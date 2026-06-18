public class App {
    public static void main(String[] args) throws Exception {

        MenuItem[] menu = {
            new Dish("Pizza", 8.50),
            new Dish("Lasagna", 10.00),
            new Drink("Acqua", 1.50),
            new Drink("Coca Cola", 3.00)
        };

        Restaurant restaurant = new Restaurant("Da Andrea", menu);

        restaurant.stampaMenu();
    
    }
}
