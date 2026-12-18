class Solution {
    public int[] sortArrayByParity(int[] nums) {

        int i = 0;
        int j = nums.length - 1;

        while (i < j) {

            // Move i until we find an odd number
            while (i < j && nums[i] % 2 == 0) {
                i++;
            }

            // Move j until we find an even number
            while (i < j && nums[j] % 2 != 0) {
                j--;
            }

            // Swap odd and even numbers
            if (i < j) {
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
            }
        }

        return nums;
    }
}
