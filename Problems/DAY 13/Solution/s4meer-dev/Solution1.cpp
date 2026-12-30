#include <vector>

using namespace std;

class Solution {
public:
    int countArrangement(int n) {
        int full = 1 << n;
        vector<int> dp(full, 0);
        dp[0] = 1;

        for (int mask = 0; mask < full; ++mask) {
            if (dp[mask] == 0) {
                continue;
            }
            int pos = __builtin_popcount(mask) + 1;
            for (int num = 1; num <= n; ++num) {
                if (mask & (1 << (num - 1))) {
                    continue;
                }
                if (num % pos == 0 || pos % num == 0) {
                    dp[mask | (1 << (num - 1))] += dp[mask];
                }
            }
        }

        return dp[full - 1];
    }
};
