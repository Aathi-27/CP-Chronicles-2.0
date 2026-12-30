// Approach: Use Bitmask DP where dp[mask][last] stores the maximum satisfaction for eating the subset 'mask' of dishes ending with dish 'last'.
// Time Complexity: O(n^2 * 2^n), where n is the number of dishes (up to 18).
// Space Complexity: O(n * 2^n), to store the DP table for all subsets and ending dishes.

#include <iostream>
#include <vector>
#include <algorithm>

using namespace std;

long long dp[1 << 18][18];
long long bonus[18][18];

int main() {
    ios::sync_with_stdio(false);
    cin.tie(nullptr);

    int n, m, k;
    cin >> n >> m >> k;

    vector<long long> a(n);
    for (int i = 0; i < n; i++) {
        cin >> a[i];
    }

    for (int i = 0; i < k; i++) {
        int x, y;
        long long c;
        cin >> x >> y >> c;
        bonus[x - 1][y - 1] = c;
    }

    for (int i = 0; i < n; i++) {
        dp[1 << i][i] = a[i];
    }

    int total_masks = 1 << n;
    long long ans = 0;

    for (int mask = 1; mask < total_masks; mask++) {
        int eaten = __builtin_popcount(mask);
        if (eaten > m) continue;

        for (int last = 0; last < n; last++) {
            if (!(mask & (1 << last))) continue;

            if (eaten == m) {
                ans = max(ans, dp[mask][last]);
                continue;
            }

            
            for (int next = 0; next < n; next++) {
                if (mask & (1 << next)) continue;
                int next_mask = mask | (1 << next);
                dp[next_mask][next] = max(
                    dp[next_mask][next],
                    dp[mask][last] + a[next] + bonus[last][next]
                );
            }
        }
    }

    cout << ans << "\n";
    return 0;
}