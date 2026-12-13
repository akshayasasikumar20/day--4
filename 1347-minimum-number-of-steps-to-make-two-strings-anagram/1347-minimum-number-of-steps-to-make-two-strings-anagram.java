
class Solution {
    public int minSteps(String s, String t) {

        // Step 1: Create frequency array
        int[] freq = new int[26];

        // Step 2: Count characters in s
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Step 3: Subtract characters in t
        for (char ch : t.toCharArray()) {
            freq[ch - 'a']--;
        }

        // Step 4: Count missing characters
        int steps = 0;

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                steps += freq[i];
            }
        }

        return steps;
    }
}
