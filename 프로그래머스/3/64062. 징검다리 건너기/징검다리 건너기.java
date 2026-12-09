class Solution {
    public int solution(int[] stones, int k) {
        int left = 1;
        int right = 200_000_000;
        int answer = 0;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (canCross(stones, k, mid)) {
                answer = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return answer;
    }

    private boolean canCross(int[] stones, int k, int people) {
        int skipCount = 0;

        for (int stone : stones) {
            if (stone < people) {
                skipCount++;
                if (skipCount >= k) {
                    return false;
                }
            } else {
                skipCount = 0;
            }
        }

        return true;
    }
}