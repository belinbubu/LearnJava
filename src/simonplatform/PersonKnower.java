package simonplatform;
import utility.Colors;
import utility.Input;
import utility.WritingTools;
import java.util.HashMap;

public class PersonKnower {
    private static HashMap<String, String> people = new HashMap<>(); //creazione di un HashMap per contenere i nomi e le frasi corrispondenti
    static {
        people.put("simone", "Lo conosco, è il miglior programmatore :))");
        people.put("giorgia", "Ah già, dolceeee sorellina!?");
        people.put("ombretta", "Yeah, abbastanza good!");
        people.put("andrea", "Yeah, abbastanza good!");
        people.put("nicola", "Oh, interesting person.");
        people.put("valeria", "Eh belin, madre di un gran calciatore.");
        people.put("jester", "JAFFATI!!!");
        //people.put("", "");
    }
    public static void personKnower() {
        WritingTools.title("riconoscitore di persone.", "Scrivi un nome:");
        System.out.println(Colors.YELLOW + "(per fermare scrivi 'stop')" + Colors.RESET);
        while (true) {
            String name = Input.SCANNER.next().toLowerCase();
            if (name.equals("stop")) {break;}  //sistema di break

            if (people.containsKey(name)) {System.out.print(people.get(name));}
            else {System.out.print("I don't know this person.");}

            System.out.print(Colors.RED + " Avanti un altro: " + Colors.RESET);
            System.out.println(Colors.YELLOW + "\n(per fermare scrivi 'stop')" + Colors.RESET);  //interfaccia ripetitiva
        }
    }
}
