import ooptests.invetorytest.InventoryInizializator;
import ooptests.oop.ObjectsMain;
import utility.Colors;

public class Main {
    public static void main(String[] args) {

        System.out.println(Colors.PURPLE + "Eseguendo i test..." + Colors.RESET);
        // Aggiungi qui i tuoi test


        ObjectsMain.objectsActivator();

        InventoryInizializator.inizializator();



        System.out.println(Colors.PURPLE + "Test completati con successo!" + Colors.RESET);
    }
}