package simonplatform;
import simonplatform.access.Loginer;
import utility.Colors;
import utility.Input;
import utility.Messages;

public class ThePlatform {
    public static void platform() {
        Loginer.login();
        System.out.println("Cosa vuoi fare oggi??" + Messages.PROGRAMSCHIOCE);
        int choice = Input.SCANNER.nextInt();
        while (true) {
            switch (choice) {
                case 1 -> Calculator.calculator();
                case 2 -> PersonKnower.personKnower();
                case 3 -> {System.out.println(Messages.SPEGNIMENTO); return;}
            }
            System.out.println("Vuoi cambiare programma?" + Messages.PROGRAMSCHIOCE);
            choice = Input.SCANNER.nextInt();
        }
    }
}
