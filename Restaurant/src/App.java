public class App {
    public static void main(String[] args) throws Exception {
        Dish[] dishes = {
                new Dish("Pizza Margherita", 8.50),
                new Dish("Lasagna", 10.00),
                new Dish("Cotoletta", 12.00)
        };

        Drink[] drinks = {
                new Drink("Acqua", 1.50),
                new Drink("Coca Cola", 3.00),
                new Drink("Birra", 4.50)
        };

        Restaurant restaurant = new Restaurant("Da Andrea", dishes, drinks);

        restaurant.stampaMenu();
    }
}
