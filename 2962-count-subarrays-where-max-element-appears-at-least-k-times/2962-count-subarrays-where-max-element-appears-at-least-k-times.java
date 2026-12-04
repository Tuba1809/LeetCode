class Solution {
    public long countSubarrays(int[] nums, int k) {
        int max = Integer.MIN_VALUE;

        // Find the maximum element in the array
        for (int num : nums) {
            max = Math.max(max, num);
        }

        int left = 0;
        int count = 0;
        long ans = 0;

        for (int right = 0; right < nums.length; right++) {

            // Count occurrences of maximum element
            if (nums[right] == max) {
                count++;
            }

            // If window has at least k maximum elements
            while (count >= k) {
                if (nums[left] == max) {
                    count--;
                }
                left++;
            }

            // All subarrays starting before left are valid
            ans += left;
        }

        return ans;
    }
}
