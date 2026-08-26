package utility;

public class MathTools {
    private MathTools() {}

    public static double add(double a, double b) {
        return a + b;
    }
    public static double subtraction(double a, double b) {return a - b;}
    public static double multiply(double a, double b) {
        return a * b;
    }
    public static double division(double a, double b) {
        return a / b;
    }

    public static double statistics(int good, int bad) {
        if (good + bad == 0) {
            return 0;
        }
        return (double) good / (good + bad) * 100;
    }
}
