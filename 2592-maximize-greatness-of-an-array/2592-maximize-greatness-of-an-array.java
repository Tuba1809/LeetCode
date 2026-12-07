import java.util.Arrays;

class Solution {
    public int maximizeGreatness(int[] nums) {
        int[] arr = nums.clone();
        Arrays.sort(arr);

        int i = 0;
        int j = 0;
        int count = 0;

        while (i < arr.length && j < arr.length) {

            if (arr[j] > arr[i]) {
                count++;
                i++;
                j++;
            } else {
                j++;
            }
        }

        return count;
    }
}
