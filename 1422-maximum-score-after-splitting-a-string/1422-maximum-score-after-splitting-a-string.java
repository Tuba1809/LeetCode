class Solution {
    public int maxScore(String s) {

        int totalOnes = 0;

        // Count total ones
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '1') {
                totalOnes++;
            }
        }

        int leftZeros = 0;
        int rightOnes = totalOnes;
        int maxScore = 0;

        // Stop at n-1 to keep the right substring non-empty
        for (int i = 0; i < s.length() - 1; i++) {

            if (s.charAt(i) == '0') {
                leftZeros++;
            } else {
                rightOnes--;
            }

            int score = leftZeros + rightOnes;

            maxScore = Math.max(maxScore, score);
        }

        return maxScore;
    }
}
