import java.util.HashMap;
import java.util.Map;

class Solution {
    public int findMaxLength(int[] nums) {
        Map<Integer, Integer> firstIndex = new HashMap<>();
        firstIndex.put(0, -1);

        int prefixSum = 0;
        int maxLength = 0;

        for (int i = 0; i < nums.length; i++) {
            prefixSum += (nums[i] == 1) ? 1 : -1;

            if (firstIndex.containsKey(prefixSum)) {
                maxLength = Math.max(maxLength, i - firstIndex.get(prefixSum));
            } else {
                firstIndex.put(prefixSum, i);
            }
        }

        return maxLength;
    }
}
