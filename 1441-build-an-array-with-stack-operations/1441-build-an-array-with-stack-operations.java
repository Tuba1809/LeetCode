import java.util.*;

class Solution {
    public List<String> buildArray(int[] target, int n) {

        List<String> ans = new ArrayList<>();

        int j = 0;

        for (int i = 1; i <= n && j < target.length; i++) {

            // Every number must first be pushed
            ans.add("Push");

            if (i == target[j]) {
                // Number is required, keep it
                j++;
            } else {
                // Number is not required, remove it
                ans.add("Pop");
            }
        }

        return ans;
    }
}
