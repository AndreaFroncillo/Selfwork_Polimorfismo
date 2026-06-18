public class Restaurant {

    private String name;
    private MenuItem[] menu;

    public Restaurant(String name, MenuItem[] menu) {
        this.name = name;
        this.menu = menu;
    }

    public void stampaMenu() {

        System.out.println("=== " + name + " ===");

        for(MenuItem item : menu) {
            System.out.println(
                item.getNome() + " - " +
                item.getPrezzo() + "€"
            );
        }
    }
}