
class Solution {
    public int strStr(String haystack, String needle) {

        int n = haystack.length();
        int m = needle.length();

        // Check each possible starting position
        for (int i = 0; i <= n - m; i++) {

            int j;

            // Compare characters
            for (j = 0; j < m; j++) {

                if (haystack.charAt(i + j) != needle.charAt(j)) {
                    break;
                }
            }

            // If all characters match
            if (j == m) {
                return i;
            }
        }

        return -1;
    }
}
