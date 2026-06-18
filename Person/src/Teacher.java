public class Teacher extends Person {

    private String materia;

    public Teacher(String nome, String cognome, int eta, String materia) {
        super(nome, cognome, eta);
        this.materia = materia;
    }

    @Override
    public void displayInfo() {
        System.out.println("Docente: " + nome + " " + cognome +
                " - Materia: " + materia);
    }
}