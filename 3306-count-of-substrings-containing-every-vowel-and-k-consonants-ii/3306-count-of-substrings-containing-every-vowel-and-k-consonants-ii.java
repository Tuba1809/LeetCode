
class Solution {

    public long countOfSubstrings(String word, int k) {
        return atMost(word, k) - atMost(word, k - 1);
    }

    private long atMost(String word, int k) {
        if (k < 0) return 0;

        int left = 0;
        int consonants = 0;

        int[] lastSeen = {-1, -1, -1, -1, -1};

        long ans = 0;

        for (int right = 0; right < word.length(); right++) {

            char ch = word.charAt(right);
            int index = getIndex(ch);

            if (index != -1) {
                lastSeen[index] = right;
            } else {
                consonants++;
            }

            while (consonants > k) {
                char leftChar = word.charAt(left);

                if (getIndex(leftChar) == -1) {
                    consonants--;
                }

                left++;
            }

            int minLast = Integer.MAX_VALUE;

            for (int pos : lastSeen) {
                minLast = Math.min(minLast, pos);
            }

            if (minLast >= left) {
                ans += minLast - left + 1;
            }
        }

        return ans;
    }

    private int getIndex(char ch) {
        if (ch == 'a') return 0;
        if (ch == 'e') return 1;
        if (ch == 'i') return 2;
        if (ch == 'o') return 3;
        if (ch == 'u') return 4;

        return -1;
    }
}

