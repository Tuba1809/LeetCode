class Solution {
    public int numberOfSubstrings(String s) {

        int[] count = new int[3];

        int left = 0;
        int ans = 0;
        int n = s.length();

        for (int right = 0; right < n; right++) {

            // Add current character
            count[s.charAt(right) - 'a']++;

            // Shrink window while all three characters exist
            while (count[0] > 0 && count[1] > 0 && count[2] > 0) {

                ans += n - right;

                // Remove leftmost character
                count[s.charAt(left) - 'a']--;
                left++;
            }
        }

        return ans;
    }
}
