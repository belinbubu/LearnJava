package utility;

public class WritingTools {
    private WritingTools() {}

    public static void title(String title, String description) {
        System.out.println(title.toUpperCase() + description);
    }

    public static void finale() {
        System.out.println("\n");
    }
}
