package tests.ooptests.polymorphisms;

public class Studente extends Persona{

    Studente(String nome, int eta){
        super(nome, eta);
    }
    @Override
    public void saluta(){
        System.out.println(this.getNome() + ": Buongiorno prof ");
    }
}
