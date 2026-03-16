import java.util.Scanner;

public class ShortestLongestWord {
    public static int findLength(String str) {
        int count = 0;
        try {
            while (true) {
                str.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {
        }
        return count;
    }
    public static String[] splitText(String text) {

        int length = findLength(text);
        int wordCount = 1;
        for (int i = 0; i < length; i++) {
            if (text.charAt(i) == ' ') {
                wordCount++;
            }
        }
        String[] words = new String[wordCount];
        int start = 0;
        int index = 0;

        for (int i = 0; i < length; i++) {
            if (text.charAt(i) == ' ') {
                words[index++] = text.substring(start, i);
                start = i + 1;
            }
        }
        words[index] = text.substring(start, length);

        return words;
    }
    public static String[][] getWordWithLength(String[] words) {

        String[][] result = new String[words.length][2];

        for (int i = 0; i < words.length; i++) {
            result[i][0] = words[i];
            result[i][1] = String.valueOf(findLength(words[i]));
        }

        return result;
    }
    public static int[] findShortestLongest(String[][] wordData) {
        int shortestIndex = 0;
        int longestIndex = 0;

        int shortestLength = Integer.parseInt(wordData[0][1]);
        int longestLength = Integer.parseInt(wordData[0][1]);

        for (int i = 1; i < wordData.length; i++) {

            int currentLength = Integer.parseInt(wordData[i][1]);

            if (currentLength < shortestLength) {
                shortestLength = currentLength;
                shortestIndex = i;
            }

            if (currentLength > longestLength) {
                longestLength = currentLength;
                longestIndex = i;
            }
        }

        return new int[]{shortestIndex, longestIndex};
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String input = sc.nextLine();
        String[] words = splitText(input);
        String[][] wordData = getWordWithLength(words);
        int[] resultIndexes = findShortestLongest(wordData);
        System.out.println("\nWord\t\tLength");
        System.out.println("-----------------------");

        for (int i = 0; i < wordData.length; i++) {
            System.out.println(wordData[i][0] + "\t\t" + wordData[i][1]);
        }
        System.out.println("\nShortest Word: " + 
            wordData[resultIndexes[0]][0] + 
            " (Length: " + wordData[resultIndexes[0]][1] + ")");

        System.out.println("Longest Word: " + 
            wordData[resultIndexes[1]][0] + 
            " (Length: " + wordData[resultIndexes[1]][1] + ")");

        sc.close();
    }
}
