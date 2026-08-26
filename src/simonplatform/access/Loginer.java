package simonplatform.access;
import utility.Colors;
import utility.Input;

public class Loginer {
    public static void login() {
        System.out.println("\nBenvenuto sulla piattaforma! Chi sei?\n1) Nuovo utente\n2) Assiduo frequentatore"); //prima intefaccia
        String utente = Input.SCANNER.nextLine();
        switch (utente) {
            case "1" -> {  //nuovo utente (registrazione)
                System.out.println("Per registrarsi, inserire il proprio nome:");
                String name = Input.SCANNER.nextLine();
                System.out.println("Inserire una frasina con cui essere salutati ai prossimi accessi:");
                String phraseNew = Input.SCANNER.nextLine();
                System.out.println("Ciao " + Colors.CYAN + name + Colors.RESET + " ... " + Colors.ORANGE + phraseNew + Colors.RESET);
            }
            case "2" -> {  //utente già registrato (accesso)
                System.out.println("Prego, inserire il proprio nome:");
                String name = Input.SCANNER.nextLine();
                System.out.println("Ciao " + Colors.CYAN + name + Colors.RESET + ".");
            }
        }
    }
}
