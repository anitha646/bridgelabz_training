import java.util.Scanner;

public class CustomStringTrim {
    public static int[] findTrimBounds(String text) {
        int start = 0;
        int end = text.length() - 1;

        while (start <= end && text.charAt(start) == ' ') {
            start++;
        }
        while (end >= start && text.charAt(end) == ' ') {
            end--;
        }
        return new int[]{start, end};
    }

    public static String createSubstring(String text, int start, int end) {
        StringBuilder sb = new StringBuilder();
        for (int i = start; i <= end; i++) {
            sb.append(text.charAt(i));
        }
        return sb.toString();
    }

    public static boolean compareStrings(String s1, String s2) {
        if (s1.length() != s2.length()) {
            return false;
        }
        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string with leading/trailing spaces: ");
        String input = scanner.nextLine();

        int[] bounds = findTrimBounds(input);
        String customTrimmed = createSubstring(input, bounds[0], bounds[1]);
        String builtInTrimmed = input.trim();

        boolean isSame = compareStrings(customTrimmed, builtInTrimmed);

        System.out.println("Custom Trimmed: "" + customTrimmed + """);
        System.out.println("Built-in Trimmed: "" + builtInTrimmed + """);
        System.out.println("Are both equal? " + isSame);
        scanner.close();
    }
}
