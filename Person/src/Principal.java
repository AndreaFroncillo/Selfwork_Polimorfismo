public class Principal extends Person {

    private String ufficio;

    public Principal(String nome, String cognome, int eta, String ufficio) {
        super(nome, cognome, eta);
        this.ufficio = ufficio;
    }

    @Override
    public void displayInfo() {
        System.out.println("Preside: " + nome + " " + cognome +
                " - Ufficio: " + ufficio);
    }
}