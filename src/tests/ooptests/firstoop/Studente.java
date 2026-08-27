package tests.ooptests.firstoop;

import java.util.Arrays;

public class Studente extends Persona{
    String materiaPreferita;
    int[] votiStoria;

    public Studente(String nome, int eta, String materiaPreferita, int[] votiStoria) {
        super(nome, eta);
        this.materiaPreferita = materiaPreferita;
        this.votiStoria = votiStoria;
    }
    public void alzaMano(){
        System.out.println(this.nome + " alza la mano");
    }
    @Override
    public String toString(){
        String resume = "\nNome: " + this.nome + " Età: " + this.eta + " Materia preferita: " + this.materiaPreferita + " Voti di Storia " + Arrays.toString(this.votiStoria);
        return resume;
    }
}
