class Solution {

    public int minZeroArray(int[] nums, int[][] queries) {

        int n = nums.length;
        int q = queries.length;

        // Check if all elements are already zero
        boolean allZero = true;

        for (int num : nums) {
            if (num != 0) {
                allZero = false;
                break;
            }
        }

        if (allZero) {
            return 0;
        }

        // Check whether all queries are sufficient
        if (!check(nums, queries, q)) {
            return -1;
        }

        int low = 0;
        int high = q;

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (check(nums, queries, mid)) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }

    // Checks whether the first k queries can make nums a zero array
    public boolean check(int[] nums, int[][] queries, int k) {

        int n = nums.length;

        int[] diff = new int[n + 1];

        // Apply the first k queries using difference array
        for (int i = 0; i < k; i++) {

            int l = queries[i][0];
            int r = queries[i][1];
            int val = queries[i][2];

            diff[l] += val;
            diff[r + 1] -= val;
        }

        int available = 0;

        // Calculate available decrement at each index
        for (int i = 0; i < n; i++) {

            available += diff[i];

            if (available < nums[i]) {
                return false;
            }
        }

        return true;
    }
}
