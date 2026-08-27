package tests.ooptests;

public class CopiareOggetti {
    private static class Persona{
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

        public void copy(Persona persona){          //copia traamite method
            this.setNome(persona.getNome());
            this.setEta(persona.getEta());
        }
        Persona(Persona persona){
            //this.copy(persona);                   //copia tramite costruttore sfruttando il metodo sopra creato
            this.setNome(persona.getNome());        //copie tramite costruttore
            this.setEta(persona.getEta());
        }
        public String toPersona(){
            String stringa = super.toString() + "  - Nome: " + getNome() + " Età: " + getEta();
            return stringa;
        }
    }
    public static void inizializer() {
        Persona persona1 = new Persona("Matteo", 17);
        Persona persona2 = new Persona("Gianni", 69);

        System.out.println(persona1.toPersona());
        System.out.println(persona2.toPersona());

        persona2.copy(persona1);
        persona1.setNome("Onorio");
        System.out.println("\n" + persona1.toPersona());
        System.out.println(persona2.toPersona());

        persona2 = persona1;
        persona1.setNome("Paolo");
        System.out.println("\n" + persona1.toPersona());
        System.out.println(persona2.toPersona());
    }
}