package tests.ooptests.firstoop;

public class Hambuger {
    String name;
    String ristorante;
    String pane;
    boolean mayo;
    boolean cipolle;
    String insalata;
    String extra;
    int prezzo;

    public Hambuger(String name, String ristorante, String pane, boolean mayo, String insalata, int prezzo){
        this.name = name;
        this.ristorante = ristorante;
        this.pane = pane;
        this.mayo = mayo;
        this.insalata = insalata;
        this.prezzo = prezzo;
    }
    /***Hambuger(String name, String ristorante, String pane, boolean cipolle, String insalata, String extra, int prezzo) {
        this.name = name;
        this.
    }*/
    public void stampHamburger() {
        System.out.println("\n" + this.name + ": " + this.ristorante + " "  + this.pane + " "  + this.mayo + " "  + this.insalata + " "  + this.prezzo);
    }
}
