import java.util.*;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereq = new int[n];

        for (int[] edge : edges) {
            prereq[edge[1]] |= (1 << edge[0]);
        }

        int size = 1 << n;
        int[] dp = new int[size];
        Arrays.fill(dp, Integer.MIN_VALUE);
        dp[0] = 0;

        for (int mask = 0; mask < size; mask++) {
            if (dp[mask] == Integer.MIN_VALUE) {
                continue;
            }

            int position = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    continue;
                }

                if ((mask & prereq[i]) == prereq[i]) {
                    int nextMask = mask | (1 << i);

                    dp[nextMask] = Math.max(
                        dp[nextMask],
                        dp[mask] + score[i] * position
                    );
                }
            }
        }

        return dp[size - 1];
    }
}
