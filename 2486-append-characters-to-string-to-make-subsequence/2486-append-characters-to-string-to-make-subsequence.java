class Solution {
    public int appendCharacters(String s, String t) {
        int i = 0;
        int j = 0;

        while (i < s.length() && j < t.length()) {

            if (s.charAt(i) == t.charAt(j)) {
                j++;
            }

            i++;
        }

        // Remaining characters of t need to be appended
        return t.length() - j;
    }
}
