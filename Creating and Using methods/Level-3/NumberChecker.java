import java.util.Scanner;

class NumberChecker {
    public static int countDigits(int number) {
        number = Math.abs(number);
        int count = 0;

        if (number == 0) return 1;

        while (number > 0) {
            count++;
            number /= 10;
        }
        return count;
    }
    public static int[] getDigitsArray(int number) {
        number = Math.abs(number);
        int count = countDigits(number);
        int[] digits = new int[count];

        for (int i = count - 1; i >= 0; i--) {
            digits[i] = number % 10;
            number /= 10;
        }
        return digits;
    }
    public static int sumOfDigits(int[] digits) {
        int sum = 0;
        for (int digit : digits) {
            sum += digit;
        }
        return sum;
    }
    public static double sumOfSquares(int[] digits) {
        double sum = 0;
        for (int digit : digits) {
            sum += Math.pow(digit, 2);
        }
        return sum;
    }
    public static boolean isHarshad(int number, int[] digits) {
        int sum = sumOfDigits(digits);
        return number % sum == 0;
    }
    public static int[][] digitFrequency(int[] digits) {
        int[][] freq = new int[10][2];
        for (int i = 0; i < 10; i++) {
            freq[i][0] = i;   
            freq[i][1] = 0;   
        }

        for (int digit : digits) {
            freq[digit][1]++;
        }

        return freq;
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        int count = NumberChecker.countDigits(number);
        System.out.println("Count of digits: " + count);

        int[] digits = NumberChecker.getDigitsArray(number);

        System.out.print("Digits: ");
        for (int digit : digits) {
            System.out.print(digit + " ");
        }

        int sum = NumberChecker.sumOfDigits(digits);
        System.out.println("\nSum of digits: " + sum);

        double squareSum = NumberChecker.sumOfSquares(digits);
        System.out.println("Sum of squares of digits: " + squareSum);

        boolean harshad = NumberChecker.isHarshad(number, digits);
        System.out.println("Is Harshad Number: " + harshad);

        int[][] frequency = NumberChecker.digitFrequency(digits);

        System.out.println("Digit Frequency:");
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i][1] > 0) {
                System.out.println("Digit " + frequency[i][0] + 
                                   " → " + frequency[i][1] + " times");
            }
        }

        sc.close();
    }
}