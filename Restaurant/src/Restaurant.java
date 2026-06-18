public class Restaurant {

    private String name;
    private Dish[] dishes;
    private Drink[] drinks;

    public Restaurant(String name, Dish[] dishes, Drink[] drinks) {
        this.name = name;
        this.dishes = dishes;
        this.drinks = drinks;
    }

    public void stampaMenu() {

        System.out.println("=== MENU DI " + name + " ===");

        System.out.println("\nPIATTI:");

        for (Dish dish : dishes) {
            System.out.println(
                    dish.getNome() + " - " +
                    dish.getPrezzo() + "€"
            );
        }

        System.out.println("\nBEVANDE:");

        for (Drink drink : drinks) {
            System.out.println(
                    drink.getNome() + " - " +
                    drink.getPrezzo() + "€"
            );
        }
    }
}