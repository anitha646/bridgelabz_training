public class NullPointerDemo {
    public static void generateException() {
        String text = null;
        System.out.println("Length: " + text.length());
    }

    public static void handleException() {
        String text = null;
        try {
            System.out.println("Length: " + text.length());
        } catch (NullPointerException e) {
            System.out.println("Caught NullPointerException: Cannot call methods on a null String.");
        } catch (RuntimeException e) {
            System.out.println("Caught RuntimeException: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        // generateException();
        handleException();
    }
}
