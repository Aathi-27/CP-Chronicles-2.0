#include <algorithm>
#include <iostream>
#include <utility>
#include <vector>

using namespace std;

int main() {
    ios::sync_with_stdio(false);
    cin.tie(nullptr);

    int n;
    long long x;
    cin >> n >> x;

    vector<long long> w(n);
    for (int i = 0; i < n; ++i) {
        cin >> w[i];
    }

    int full = 1 << n;
    vector<pair<int, long long>> dp(full, {n + 1, 0});
    dp[0] = {1, 0};

    for (int mask = 0; mask < full; ++mask) {
        auto [rides, weight] = dp[mask];
        for (int i = 0; i < n; ++i) {
            if (mask & (1 << i)) {
                continue;
            }
            pair<int, long long> nextState;
            if (weight + w[i] <= x) {
                nextState = {rides, weight + w[i]};
            } else {
                nextState = {rides + 1, w[i]};
            }
            int nextMask = mask | (1 << i);
            if (nextState < dp[nextMask]) {
                dp[nextMask] = nextState;
            }
        }
    }

    cout << dp[full - 1].first << '\n';
    return 0;
}
