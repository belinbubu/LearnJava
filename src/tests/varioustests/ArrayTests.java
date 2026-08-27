package tests.varioustests;

public class ArrayTests {
    private static void arrayFor() {
        int[] numbers = {1, 2, 3};  //ciclare un array con for
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }
        String[] names = {"simone", "giorgia", "ombretta"};  //ciclare un array con for-each
        for (String name : names) {
            System.out.println(name);
        }
    }
}
