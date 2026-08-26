import java.util.Scanner;

public class Basics {
    private static void datatypes() {
        //PRIMITIVE
        boolean TrueOrFalse = true;
            //boolean moreThan1000 = (numbers > 1000);   //this will contain "false" if numbers < 1000, and "true" if numbers > 1000
        byte numberOrCharacter = 12;
            short smallNumbers = 253;
            int numbers = 23641;
            long longNumbers = 574_520_475_902_475L; //very important the "L" or "l" at the end
        double decimal15digits = 0.590257087;
            float decimal6digits = 0.746F; //very important the "F" or "f" at the end
        char letters = 'f'; //'d' 'G' '3' '?'
        //REFERENCES
        String sentence = "sentence";
        Scanner scanner = new Scanner(System.in);
        //CONVENCTIONS
        int agePerson = 34; //variabile
        int EARTH_WEIGHT = 100000; //constants
    }

    private static void methods() {
        /*
        public - private  {
            "vuoto" = puoi chiamare il method solo su un oggetto della classe stessa
               -
            static = puoi chiamare il method anche su una cosa che non sia un oggetto della classe stessa {
                void = no return
                final

                int,double,char, = return those primitive datatypes
                String, = return those NON -primitive datatypes;
            }
        } */
    }

    public static void statements() {
        Scanner scanner = new Scanner(System.in);
        String sample = scanner.next();
        if (sample.equals("a")) {/*does what is inside, IF parameter corresponds*/}
        else if (sample.equals("b")) {/*does what is inside, ONLY IF parameters of the precedents are FALSE (don't correspond)*/}
        else {/*does what is inside, ONLY IF NO parameters is matched*/}
        for (int i = 0; i < 5; i++) {/*does what is inside in LOOP, until i=max*/}
        //while
    }

    public static void operators() {
        /*
                    LOGIC
        && || !
                    COMPARATORS
        > >= < <= == !=
                    SHORT HAND
        += -= *= /= ++ --
         */
    }
}