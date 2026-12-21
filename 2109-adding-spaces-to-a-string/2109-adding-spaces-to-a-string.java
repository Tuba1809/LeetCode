class Solution {
    public String addSpaces(String s, int[] spaces) {

        StringBuilder sb = new StringBuilder();

        int j = 0;

        for (int i = 0; i < s.length(); i++) {

            // Insert space before the required index
            if (j < spaces.length && i == spaces[j]) {
                sb.append(' ');
                j++;
            }

            // Add current character
            sb.append(s.charAt(i));
        }

        return sb.toString();
    }
}
