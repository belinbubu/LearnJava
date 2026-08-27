public class NotesBasics {
    private NotesBasics() {}
    /**
        This class is a collection of notes about the basics of Java programming.
        It contains information about datatypes, methods, statements, keywords and operators.

    inheritance {
        public class classChild extends classParent = la classChild eredita methods e attributes della classParent
        super() = chiama il costruttore della classParent, dovendogli reindicare i parametri necessitati

                ABSTRACT CLASSES
        public abstract class classParent = crea la classe astratta, che è solamente ereditabile, non può creare oggetti o funzioni
        public class subclass extends classParent = crea la classe figlia
                INTERFACES
        sono come le abstract class, PERÒ:
            una subclass può avere SOLO UNA superclass
            una class può avere diverse interface, e una interface può essere implementata da diverse classes (come la asbtract class)
                POLYMORPHISM
        DEF = capacità di una reference di identificarsi con più tipi di dato (di base, un oggetto di una subclass può essere trattato come oggetto della superclass)
        per eseguire dei methods su oggetti in polimorfismo, assicurati di avere il metodo base nella superclass, e i metodi override nelle subclasses
    }
    encapsulation {
        DEF = processo in cui nascondiamo attributi all'esterno mettendoli private, che sono accessibili sono tramite methods (getters/setters)
     }

    keywords() {

            MODIFICATORI DI ACCESSO                 [class / package / subclass / global]
        public = accessibile da ovunque                         [si si si si]
        protected =                                             [si si si no]
        default ("vuoto") =                                     [si si no no]
        private = accessibile solo all'interno della classe     [si no no no]

        { default ("vuoto") = ATTRIBUTES: valore "personalizzabile" per ogni istanza della classe
                              METHODS: il method può essere chiamato solo su un oggetto della classe stessa
           static = ATTRIBUTES: valore condiviso da tutte le istanze della classe, non è "personalizzabile"
                    METHODS: il method appartiene alla classe stessa, puoi chiamarlo anche su una cosa che non sia un oggetto
           final = ATTRIBUTES: non può essere modificato; gli appartiene un valore fisso }

    }


    methods {
        { void = no return
          int,double,char, = return those primitive datatypes
          String, = return those reference datatypes; }

                OVERRIDED METHODS
        @Override
        methodName() {sovrascrive un metodo ereditato a cui viene cambiato comportamento per la classe specifica}
                OVERLOADED METHODS
        methodName() {methods con lo stesso nome, ma con parametri diversi che di conseguenza farà cose diverse}
    }
    statements() {
        if()  {does what is inside, IF parameter is matched}
        else if () {does what is inside, ONLY IF parameters of the precedents are FALSE}
        else {does what is inside, ONLY IF the precedents are unmatched (all FALSE)}
        switch() {
            case 1: {does what is inside, IF parameter is matched}
            default: {does what is inside, ONLY IF the precedents are unmatched (all FALSE)}
        }
        while () {does what is inside in LOOP, until condition is FALSE}
        do - while () {does what is inside in LOOP, until condition is FALSE, but it will do it at least once}
        for (int i = 0; i < 5; i++) {does what is inside in LOOP, until condition is FALSE. si usa quando si sa quante volte fare il ciclo}
        for-each (datatype dato: array) {Per ogni oggetto datatype contenuto in array, chiamalo temporaneamente dato ed esegui il blocco di codice}
     }


    operators() {
                    LOGIC
        && || !
                    COMPARATORS
        > >= < <= == !=
                    SHORT HAND
        += -= *= /= ++ --
    }

    datatypes() {
                    PRIMITIVE
        boolean TrueOrFalse = true;
                boolean moreThan1000 = (numbers > 1000);  //this will contain "false" if numbers < 1000, and "true" if numbers > 1000
        byte numberOrCharacter = 12;
            short smallNumbers = 253;
            int numbers = 23641;
            long longNumbers = 574_520_475_902_475L;  //very important the "L" or "l" at the end
        double decimal15digits = 0.590257087;
            float decimal6digits = 0.746F;  //very important the "F" or "f" at the end
        char letters = 'f' 'd' 'G' '3' '?'
                   REFERENCES
        Boolean true = true;
        Integer number = 12;
        Double decimal = 0.746;
        Character letter = 'f';
        String sentence = "sentence";
        Scanner scanner = new Scanner(System.in);

                    CONVENCTIONS
        int agePerson = 34; //variabile
        int EARTH_WEIGHT = 100000; //constants
        }

    arrays() {
                    SEMPLICI
        int[] numbers = new int[5];  //creazione di un array di 5 numeri, VUOTO   //dimensione precisata
        numbers[0] = 1;  //assegnazione di un valore all'array con posizione 0
        int[] numbers2 = {1, 2, 3, 4, 5};  //array di 5 numeri (precisata), CON CONTENUTO già precisato
                    2D
        String[][] classe = new String[3][5];  //creazione di un array 2D 3x5, VUOTO
        classe[0][3] = "Simone";  //assegnazione di un valore all'array con posizione 0,3
        String[][] classe2 = {
        {"Simone", "Giorgia", "Ombretta"},
        {"Andrea", "Nicola", "Luca"} };  //array 2D 2x3, CON CONTENUTO già precisato
                    ARRAY LIST
        ArrayList<String> names = new ArrayList<String>();  //creazione di un ArrayList, VUOTO
        names.add("Simone");  //aggiunta di un valore all'ArrayList
        ArrayList<String> names2 = new ArrayList<String>(Arrays.asList("Simone", "Giorgia", "Ombretta"));  //creazione di un ArrayList, CON CONTENUTO già precisato
        }

     */
}