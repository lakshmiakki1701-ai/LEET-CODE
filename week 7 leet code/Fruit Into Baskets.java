import java.util.HashMap;
import java.util.Map;

class Solution {
    public int totalFruit(int[] fruits) {
        Map<Integer, Integer> basketCount = new HashMap<>();
        int left = 0;
        int maxFruits = 0;

        for (int right = 0; right < fruits.length; right++) {
            int fruit = fruits[right];
            basketCount.put(fruit, basketCount.getOrDefault(fruit, 0) + 1);

            while (basketCount.size() > 2) {
                int leftFruit = fruits[left];
                int updatedCount = basketCount.get(leftFruit) - 1;
                if (updatedCount == 0) {
                    basketCount.remove(leftFruit);
                } else {
                    basketCount.put(leftFruit, updatedCount);
                }
                left++;
            }

            maxFruits = Math.max(maxFruits, right - left + 1);
        }

        return maxFruits;
    }
}
