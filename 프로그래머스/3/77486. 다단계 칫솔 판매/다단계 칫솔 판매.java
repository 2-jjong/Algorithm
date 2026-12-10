import java.util.*;

class Solution {
    public int[] solution(String[] enroll, String[] referral, String[] seller, int[] amount) {
        int n = enroll.length;
        Map<String, Integer> idMap = new HashMap<>(n);

        for (int i = 0; i < n; i++) {
            idMap.put(enroll[i], i);
        }

        int[] parent = new int[n];
        for (int i = 0; i < n; i++) {
            if (referral[i].equals("-")) {
                parent[i] = -1;
            } else {
                parent[i] = idMap.get(referral[i]);
            }
        }

        int[] totalProfit = new int[n];

        for (int i = 0; i < seller.length; i++) {
            int curr = idMap.get(seller[i]);
            int money = amount[i] * 100;

            while (curr != -1 && money > 0) {
                int commission = money / 10;
                totalProfit[curr] += money - commission;

                money = commission;
                curr = parent[curr];
            }
        }

        return totalProfit;
    }
}