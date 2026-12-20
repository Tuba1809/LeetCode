class Solution {
    public int minimumLength(String s) {

        int left = 0;
        int right = s.length() - 1;

        while (left < right) {

            // If both end characters are different
            if (s.charAt(left) != s.charAt(right)) {
                break;
            }

            char ch = s.charAt(left);

            // Remove matching characters from the left
            while (left <= right && s.charAt(left) == ch) {
                left++;
            }

            // Remove matching characters from the right
            while (left <= right && s.charAt(right) == ch) {
                right--;
            }
        }

        return right - left + 1;
    }
}
