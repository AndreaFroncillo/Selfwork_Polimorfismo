public abstract class Person {

    protected String nome;
    protected String cognome;
    protected int eta;

    public Person(String nome, String cognome, int eta) {
        this.nome = nome;
        this.cognome = cognome;
        this.eta = eta;
    }

    public abstract void displayInfo();
    
}
