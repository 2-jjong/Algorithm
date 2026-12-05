class Solution {
    public long solution(int[] sequence) {
        long maxSum1 = 0;
        long maxSum2 = 0;
        long currentSum1 = 0;
        long currentSum2 = 0;
        int pulse = 1;

        for (int num : sequence) {
            long val1 = (long) num * pulse;
            long val2 = (long) num * -pulse;

            currentSum1 = Math.max(val1, currentSum1 + val1);
            maxSum1 = Math.max(maxSum1, currentSum1);

            currentSum2 = Math.max(val2, currentSum2 + val2);
            maxSum2 = Math.max(maxSum2, currentSum2);

            pulse *= -1;
        }

        return Math.max(maxSum1, maxSum2);
    }
}