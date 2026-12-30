import java.util.TreeSet;

class Solution {
    public int maxSumSubmatrix(int[][] matrix, int k) {
        int m = matrix.length;
        int n = matrix[0].length;
        int maxSum = Integer.MIN_VALUE;

        for (int top = 0; top < m; top++) {
            int[] colSum = new int[n];

            for (int bottom = top; bottom < m; bottom++) {
                for (int c = 0; c < n; c++) {
                    colSum[c] += matrix[bottom][c];
                }

                TreeSet<Integer> prefixSums = new TreeSet<>();
                prefixSums.add(0);
                int currentSum = 0;

                for (int sum : colSum) {
                    currentSum += sum;
                    Integer target = prefixSums.ceiling(currentSum - k);
                    if (target != null) {
                        maxSum = Math.max(maxSum, currentSum - target);
                    }
                    prefixSums.add(currentSum);
                }

                if (maxSum == k) {
                    return k;
                }
            }
        }

        return maxSum;
    }
}
