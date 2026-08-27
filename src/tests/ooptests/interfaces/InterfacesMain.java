package tests.ooptests.interfaces;

public class InterfacesMain {
    public static void inizializer() {
        Leone leone = new Leone();
        Gazzella gazzella = new Gazzella();
        Pesce pesce = new Pesce();

        leone.caccia();
        gazzella.scappa();
        pesce.caccia();
        pesce.scappa();
    }
}
