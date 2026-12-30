#include <algorithm>
#include <iostream>
#include <vector>

using namespace std;

int main() {
    ios::sync_with_stdio(false);
    cin.tie(nullptr);

    int n, m, k;
    cin >> n >> m >> k;

    vector<long long> a(n);
    for (int i = 0; i < n; ++i) {
        cin >> a[i];
    }

    vector<vector<long long>> bonus(n, vector<long long>(n, 0));
    for (int i = 0; i < k; ++i) {
        int x, y;
        long long c;
        cin >> x >> y >> c;
        bonus[x - 1][y - 1] = c;
    }

    int full = 1 << n;
    vector<long long> dp(full * n, -1);
    for (int i = 0; i < n; ++i) {
        dp[(1 << i) * n + i] = a[i];
    }

    long long ans = 0;
    for (int mask = 1; mask < full; ++mask) {
        int cnt = __builtin_popcount(mask);
        if (cnt > m) {
            continue;
        }
        int base = mask * n;
        if (cnt == m) {
            for (int last = 0; last < n; ++last) {
                ans = max(ans, dp[base + last]);
            }
            continue;
        }
        for (int last = 0; last < n; ++last) {
            long long cur = dp[base + last];
            if (cur < 0) {
                continue;
            }
            for (int nxt = 0; nxt < n; ++nxt) {
                if (mask & (1 << nxt)) {
                    continue;
                }
                int nextIdx = (mask | (1 << nxt)) * n + nxt;
                long long cand = cur + a[nxt] + bonus[last][nxt];
                if (cand > dp[nextIdx]) {
                    dp[nextIdx] = cand;
                }
            }
        }
    }

    cout << ans << '\n';
    return 0;
}
