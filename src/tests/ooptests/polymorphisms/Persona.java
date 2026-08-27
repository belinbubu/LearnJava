package tests.ooptests.polymorphisms;

public class Persona {
    private String nome;
    private int eta;

    Persona(String nome, int eta){
        this.eta = eta;
        this.nome = nome;
    }


    public String getNome(){
        return nome;
    }
    public int getEta() {
        return eta;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setEta(int eta) {
        this.eta = eta;
    }
    public void copy(Persona persona){          //copia tramite method
        this.setNome(persona.getNome());
        this.setEta(persona.getEta());
    }
    public String toPersona(){
        String stringa = super.toString() + "  - Nome: " + getNome() + " Età: " + getEta();
        return stringa;
    }
    public void saluta(){

    }
}
