package tests.ooptests.firstoop;

public class Persona {
    String nome;
    String lavoro;
    int eta;
    boolean piaceMontagna;
    static int numeroPersone;

    Persona(String nome, String lavoro, int eta, boolean piaceMontagna) {  //constructor per object Persona
        this.nome = nome;
        this.lavoro = lavoro;
        this.eta = eta;
        this.piaceMontagna = piaceMontagna;
        numeroPersone++;
    }
    public Persona(String nome, int eta) {  //constructor overloaded per permettere creazione constructor Studente.Studente
        this.nome = nome;
        this.lavoro = lavoro;
        this.eta = eta;
        numeroPersone++;
    }
    @Override
    public String toString(){
        String resume = "\nNome: " + this.nome + " Lavoro: " + this.lavoro + " Età: " + this.eta + " Piace la montagna: " + this.piaceMontagna;
        return resume;
    }
    public void saluta(Persona daSalutare){
        System.out.println("Ciao " + daSalutare.nome + " sono io, " + this.nome);
    }
    public static void mostra(){
        System.out.println("Numero persone create: " + numeroPersone);
    }

}
