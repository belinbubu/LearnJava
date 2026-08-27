package utility;

public class MathTools {
    private MathTools() {}

    public static double add(double a, double b) {
        return a + b;
    }
    public static double subtract(double a, double b) {return a - b;}
    public static double multiply(double a, double b) {
        return a * b;
    }
    public static double divide(double a, double b) {
        return a / b;
    }

    public static double statistics(int good, int bad) {
        if (good + bad == 0) {
            return 0;
        }
        return (double) good / (good + bad) * 100;
    }
}
