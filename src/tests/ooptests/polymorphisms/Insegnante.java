package tests.ooptests.polymorphisms;

public class Insegnante extends Persona{

    Insegnante(String nome, int eta){
        super(nome, eta);
    }

    @Override
    public void saluta(){
        System.out.println("Ciao ragazzi.\n" + this.getNome() + " entra in classe e inizia la lezione.");
    }
}
