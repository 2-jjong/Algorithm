import java.util.Arrays;

class Solution {
    public int solution(int[][] data, int col, int row_begin, int row_end) {
        int colIdx = col - 1;

        Arrays.sort(data, (a, b) -> {
            if (a[colIdx] != b[colIdx]) {
                return Integer.compare(a[colIdx], b[colIdx]);
            }
            
            return Integer.compare(b[0], a[0]);
        });

        int answer = 0;

        for (int i = row_begin; i <= row_end; i++) {
            int sum = 0;
            
            for (int val : data[i - 1]) {
                sum += val % i;
            }
            
            answer ^= sum;
        }

        return answer;
    }
}