package tests.ooptests.interfaces;

public class Pesce implements Predatore, Preda{

    @Override
    public void caccia() {
        System.out.println("Lo squalo va a caccia di pesce");
    }

    @Override
    public void scappa() {
        System.out.println("Nemo è inseguito dallo squalo");
    }
}
