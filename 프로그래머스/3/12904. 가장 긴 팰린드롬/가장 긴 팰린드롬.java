class Solution {
    public int solution(String s) {
        int n = s.length();
        if (n <= 1) {
            return n;
        }

        int maxLen = 1;

        for (int i = 0; i < n; i++) {
            int oddLen = expand(s, i, i);
            int evenLen = expand(s, i, i + 1);
            maxLen = Math.max(maxLen, Math.max(oddLen, evenLen));
        }

        return maxLen;
    }

    private int expand(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        
        return right - left - 1;
    }
}