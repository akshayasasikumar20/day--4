
class Solution {
    public String reverseWords(String s) {

        // Step 1: Convert string to character array
        char[] arr = s.toCharArray();

        int start = 0;

        // Step 2: Traverse the string
        while (start < arr.length) {

            // Find the end of current word
            int end = start;

            while (end < arr.length && arr[end] != ' ') {
                end++;
            }

            // Reverse the current word
            int left = start;
            int right = end - 1;

            while (left < right) {

                char temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;

                left++;
                right--;
            }

            // Move to next word
            start = end + 1;
        }

        // Step 3: Convert array back to string
        return new String(arr);
    }
}
