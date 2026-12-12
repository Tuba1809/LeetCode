class Solution {
    public int numberOfBeams(String[] bank) {

        int prev = 0;
        int ans = 0;

        for (String row : bank) {

            int count = 0;

            // Count security devices in current row
            for (int j = 0; j < row.length(); j++) {
                if (row.charAt(j) == '1') {
                    count++;
                }
            }

            // Calculate beams if current row is not empty
            if (count > 0) {
                ans += prev * count;
                prev = count;
            }
        }

        return ans;
    }
}
