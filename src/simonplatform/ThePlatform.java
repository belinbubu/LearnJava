package simonplatform;
import simonplatform.access.Loginer;
import utility.Colors;
import utility.Input;

public class ThePlatform {
    public static void platform() {
        Loginer.login();
        System.out.println("Cosa vuoi fare oggi??\n1) calcolatrice\n2) riconoscere le persone\n3) spegnere");
        int choice = Input.SCANNER.nextInt();
        while (true) {
            switch (choice) {
                case 1 -> Calculator.calculator();
                case 2 -> PersonKnower.personKnower();
                case 3 -> {System.out.println(Colors.RED + "Spegnimento in corso..." + Colors.RESET); return;}
            }
            System.out.println("Vuoi cambiare programma?\n1) calcolatrice\n2) riconoscere le persone\n3) spegnere");
            choice = Input.SCANNER.nextInt();
        }
    }
}
