import java.util.Scanner;

class PalindromeChecker {

    String text;

    PalindromeChecker(String text) {
        this.text = text;
    }

    boolean isPalindrome() {

        String original = text.toLowerCase();
        String reversed = "";

        for (int i = original.length() - 1; i >= 0; i--) {
            reversed += original.charAt(i);
        }

        return original.equals(reversed);
    }

    void displayResult() {
        if (isPalindrome())
            System.out.println("The text is a Palindrome.");
        else
            System.out.println("The text is NOT a Palindrome.");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text: ");
        String input = sc.nextLine();

        PalindromeChecker checker = new PalindromeChecker(input);
        checker.displayResult();

        sc.close();
    }
}