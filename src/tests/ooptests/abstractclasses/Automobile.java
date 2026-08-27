package tests.ooptests.abstractclasses;

public class Automobile extends Veicolo{

    @Override
    void muovi() {
        System.out.println("La macchina si sta muovendo...");
    }

    @Override
    void frena() {
        System.out.println("La macchina ha frenato: è ferma.");
    }

    @Override
    void curva() {
        System.out.println("La macchina sta svoltando a destra");
    }
}
