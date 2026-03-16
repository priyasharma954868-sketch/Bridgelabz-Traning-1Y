import java.util.Scanner;

public class CustomTrimProgram {

    public static int[] findTrimIndexes(String text) {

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

    public static String customSubstring(String text, int start, int end) {

        String result = "";

        for (int i = start; i <= end; i++) {
            result += text.charAt(i);
        }

        return result;
    }
    public static boolean compareStrings(String str1, String str2) {

        if (str1.length() != str2.length()) {
            return false;
        }

        for (int i = 0; i < str1.length(); i++) {
            if (str1.charAt(i) != str2.charAt(i)) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string with leading/trailing spaces: ");
        String input = sc.nextLine();
        int[] indexes = findTrimIndexes(input);

        String customTrimmed = "";
		
        if (indexes[0] <= indexes[1]) {
            customTrimmed = customSubstring(input, indexes[0], indexes[1]);
        }
        String builtInTrimmed = input.trim();
        boolean isSame = compareStrings(customTrimmed, builtInTrimmed);
        System.out.println("\nCustom Trim Result: \"" + customTrimmed + "\"");
        System.out.println("Built-in Trim Result: \"" + builtInTrimmed + "\"");
        System.out.println("Are both results same? " + isSame);

        sc.close();
    }
}
