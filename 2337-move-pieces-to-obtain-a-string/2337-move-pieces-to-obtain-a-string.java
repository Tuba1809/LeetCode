class Solution {
    public boolean canChange(String start, String target) {
        int i = 0;
        int j = 0;
        int n = start.length();

        while (i < n || j < n) {

            // Skip blank spaces in start
            while (i < n && start.charAt(i) == '_') {
                i++;
            }

            // Skip blank spaces in target
            while (j < n && target.charAt(j) == '_') {
                j++;
            }

            // Both strings have no more pieces
            if (i == n && j == n) {
                return true;
            }

            // One string has a piece but the other doesn't
            if (i == n || j == n) {
                return false;
            }

            // Pieces must be of the same type
            if (start.charAt(i) != target.charAt(j)) {
                return false;
            }

            // L can only move left
            if (start.charAt(i) == 'L' && i < j) {
                return false;
            }

            // R can only move right
            if (start.charAt(i) == 'R' && i > j) {
                return false;
            }

            i++;
            j++;
        }

        return true;
    }
}
