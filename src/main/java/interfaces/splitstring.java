package interfaces;

public class splitstring {

    public static void main(String[] args) {

        String s = "Test output";                     // Step 1: Input string
        String[] words = s.split(" ");                // Step 2: Split into words
        String reversedString = "";                   // Step 3: Initialize final string

        for (String word : words) {                   // Step 4: Loop each word
            String reverseWord = "";                  // Step 4a: Initialize reversed word

            for (int i = word.length() - 1; i >= 0; i--) { // Step 4b: Reverse characters
                reverseWord = reverseWord + word.charAt(i);
            }

            reversedString = reversedString + reverseWord + " "; // Step 4c: Add to final string
        }

        System.out.println(reversedString.trim());    // Step 5: Print
    }
}
