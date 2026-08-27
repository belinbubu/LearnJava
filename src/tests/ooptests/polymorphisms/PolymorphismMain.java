package tests.ooptests.polymorphisms;

public class PolymorphismMain {
    public static void inizializer(){
        Studente studente1 = new Studente("Pino", 15);
        Studente studente2 = new Studente("Lucia", 14);
        Insegnante insegnante1 = new Insegnante("Gianna", 63);

        Persona[] classe = {studente2, studente1, insegnante1};

        for(Persona persona: classe){
            persona.saluta();
        }
    }
}
