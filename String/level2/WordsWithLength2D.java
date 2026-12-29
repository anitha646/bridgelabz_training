import java.util.Scanner;

public class WordsWithLength2D {
    public static int findLength(String text) {
        int count = 0;
        try {
            while (true) {
                text.charAt(count);
                count++;
            }
        } catch (IndexOutOfBoundsException e) {
            return count;
        }
    }

    public static String[] splitWordsCustom(String text) {
        int len = findLength(text);
        if (len == 0) {
            return new String[0];
        }

        int wordCount = 1;
        for (int i = 0; i < len; i++) {
            if (text.charAt(i) == ' ') {
                wordCount++;
            }
        }

        int[] spaceIndexes = new int[wordCount + 1];
        spaceIndexes[0] = -1;
        int pos = 1;
        for (int i = 0; i < len; i++) {
            if (text.charAt(i) == ' ') {
                spaceIndexes[pos++] = i;
            }
        }
        spaceIndexes[wordCount] = len;

        String[] words = new String[wordCount];
        for (int i = 0; i < wordCount; i++) {
            StringBuilder sb = new StringBuilder();
            for (int j = spaceIndexes[i] + 1; j < spaceIndexes[i + 1]; j++) {
                sb.append(text.charAt(j));
            }
            words[i] = sb.toString();
        }
        return words;
    }

    public static String[][] getWordsAndLengths(String[] words) {
        String[][] result = new String[words.length][2];
        for (int i = 0; i < words.length; i++) {
            result[i][0] = words[i];
            result[i][1] = String.valueOf(findLength(words[i]));
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a line of text: ");
        String text = scanner.nextLine();

        String[] words = splitWordsCustom(text);
        String[][] wordLengthTable = getWordsAndLengths(words);

        System.out.printf("%-20s %-10s%n", "Word", "Length");
        System.out.println("------------------------------");
        for (String[] row : wordLengthTable) {
            int lengthVal = Integer.parseInt(row[1]);
            System.out.printf("%-20s %-10d%n", row[0], lengthVal);
        }
        scanner.close();
    }
}
