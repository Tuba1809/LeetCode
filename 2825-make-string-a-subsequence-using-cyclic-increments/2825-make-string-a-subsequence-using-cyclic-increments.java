class Solution {
    public boolean canMakeSubsequence(String str1, String str2) {
        int j = 0;

        for (int i = 0; i < str1.length() && j < str2.length(); i++) {

            char original = str1.charAt(i);

            // Increment character cyclically
            char next = (char) ((original - 'a' + 1) % 26 + 'a');

            // Check if either character matches
            if (str2.charAt(j) == original ||
                str2.charAt(j) == next) {
                j++;
            }
        }

        return j == str2.length();
    }
}
