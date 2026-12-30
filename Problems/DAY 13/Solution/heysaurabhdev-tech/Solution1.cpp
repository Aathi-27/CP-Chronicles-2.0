// Approach: Bitmask DP with memoization.
// Each bit represents whether a number has been used.
// Try valid unused numbers at each position.
//
// Time Complexity: O(n * 2^n)
// Space Complexity: O(2^n)

class Solution {
public:
    int countArrangement(int n) {
        vector<int> dp(1 << n, -1);
        return solve(1, 0, n, dp);
    }

    int solve(int pos, int mask, int n, vector<int>& dp) {
        if (pos > n) {
            return 1;
        }

        if (dp[mask] != -1) {
            return dp[mask];
        }

        int count = 0;

        for (int num = 1; num <= n; num++) {
            if (mask & (1 << (num - 1))) {
                continue;
            }

            if (num % pos == 0 || pos % num == 0) {
                count += solve(
                    pos + 1,
                    mask | (1 << (num - 1)),
                    n,
                    dp
                );
            }
        }

        return dp[mask] = count;
    }
};
