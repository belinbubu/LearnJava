package tests.ooptests;

public class Encapsulation {
    private static class Persona{
        private String nome;
        private int eta;

        Persona(String nome, int eta){
            this.nome = nome;
            this.eta = eta;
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
    }
    public static void inizializer() {
        Persona persona1 = new Persona("Marco", 15);
        System.out.println(persona1.getNome());
        System.out.println(persona1.getEta());
        persona1.setEta(36);
        System.out.println("Cresce velocemente: " + persona1.getEta());
    }
}