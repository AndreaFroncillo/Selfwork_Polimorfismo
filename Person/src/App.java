public class App {
    public static void main(String[] args) throws Exception {
        Person[] persone = {
                new Student("Mario", "Rossi", 17, 8.5),
                new Teacher("Anna", "Verdi", 45, "Matematica"),
                new Principal("Luca", "Bianchi", 55, "Presidenza")
        };

        for (Person p : persone) {
            p.displayInfo();
        }
    }
}
