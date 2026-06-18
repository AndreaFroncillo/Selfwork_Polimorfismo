public class Student extends Person {

    private double media;

    public Student(String nome, String cognome, int eta, double media) {
        super(nome, cognome, eta);
        this.media = media;
    }

    @Override
    public void displayInfo() {
        System.out.println("Studente: " + nome + " " + cognome +
                " - Media: " + media);
    }
}