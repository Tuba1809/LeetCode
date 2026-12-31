class Solution {
    public int[] decrypt(int[] code, int k) {

        int n = code.length;
        int[] ans = new int[n];

        if (k == 0) {
            return ans;
        }

        int sum = 0;

        // Calculate the initial window
        if (k > 0) {
            for (int i = 1; i <= k; i++) {
                sum += code[i % n];
            }
        } else {
            for (int i = n + k; i < n; i++) {
                sum += code[i];
            }
        }

        // Calculate the answer for every position
        for (int i = 0; i < n; i++) {

            ans[i] = sum;

            if (k > 0) {
                // Remove the element leaving the window
                sum -= code[(i + 1) % n];

                // Add the next element
                sum += code[(i + k + 1) % n];

            } else {
                // Remove the element leaving the window
                sum -= code[(i + n + k) % n];

                // Add the previous element
                sum += code[i];
            }
        }

        return ans;
    }
}
