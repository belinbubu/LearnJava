package simonplatform;
import utility.Colors;
import utility.Input;
import utility.MathTools;
import utility.WritingTools;

public class Calculator {
    public static void calculator() {
        WritingTools.title("calcolatrice. ", "Digita un'operazione.");
        while (true) {
            System.out.print("Primo numero " + Colors.YELLOW + "(to stop write 'stop')" + Colors.RESET + ": ");  //interfaccia ripetitiva
            String input = Input.SCANNER.next();
            if(input.equals("stop")){break;}
            double inputA = Double.parseDouble(input);
            System.out.print("operazione (*, /, +, -, ^, sqrt): ");
            String operation = Input.SCANNER.next();
            if (operation.equals("sqrt")) {  //operazione monoinput sqrt
                System.out.println(Colors.GREEN + "Risultato: " + Math.sqrt(inputA) + Colors.RESET);
                continue;
            }
            System.out.print("Secondo numero: ");
            double inputB = Input.SCANNER.nextDouble();

            double result;
            switch (operation) {   //output di risultati
                case "*" -> result = MathTools.multiply(inputA, inputB);
                case "+" -> result = MathTools.add(inputA, inputB);
                case "/" -> result = MathTools.division(inputA, inputB);
                case "-" -> result = MathTools.subtraction(inputA, inputB);
                case "^" -> result = Math.pow(inputA, inputB);
                default -> {
                    System.out.println(Colors.RED + "Not a valid operation" + Colors.RESET);
                    continue;
                }
            }
            System.out.println(Colors.GREEN + "Risultato: " + result + Colors.RESET);
        }
    }
}
