# Approach: I used bit mask DP
# mask represents the numbers already used in the arrangement.
# dp[mask] stores the number of valid arrangements using those numbers.
# mask.bit_count()+1 determines the next position to fill.
# Try every unused number i that satisfies i%pos==0 or pos%i==0.
# Update the DP state by marking i as used.
# dp[-1] returns the total beautiful arrangements when all numbers are used.
# Time Complexity: O(n*2^n)
# Space Complexity: O(2^n)
class Solution:
    def countArrangement(self, n: int) -> int:
        dp = [0] * (1 << n)
        dp[0] = 1
        for mask in range(1 << n):
            pos = mask.bit_count() + 1
            for i in range(1, n + 1):
                if not mask & (1 << (i - 1)) and (i % pos == 0 or pos % i == 0):
                    dp[mask | (1 << (i - 1))] += dp[mask]
        return dp[-1]
