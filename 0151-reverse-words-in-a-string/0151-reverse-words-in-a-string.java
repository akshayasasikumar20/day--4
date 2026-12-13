
class Solution {
    public String reverseWords(String s) {

        // Step 1: Remove extra spaces and split words
        String[] words = s.trim().split("\\s+");

        // Step 2: Create StringBuilder
        StringBuilder result = new StringBuilder();

        // Step 3: Traverse words in reverse order
        for (int i = words.length - 1; i >= 0; i--) {

            // Add current word
            result.append(words[i]);

            // Add single space between words
            if (i > 0) {
                result.append(" ");
            }
        }

        // Step 4: Return final string
        return result.toString();
    }
}
