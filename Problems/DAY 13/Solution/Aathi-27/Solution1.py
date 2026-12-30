"""LeetCode 526 - Beautiful Arrangement.

Count the permutations of 1..n where every value sits at a position it divides
or is divided by: for the value v placed at position i, v % i == 0 or i % v == 0.

Backtracking over positions, with a bitmask of the values already used. At each
position only the unused values that divide the position (or are divisible by
it) are tried, so the branching stays small: n <= 15 in the original problem.
"""

from sys import stdin


class Solution:
    def countArrangement(self, n: int) -> int:
        if n <= 0:
            return 0

        # candidates[i] = values that may sit at position i (positions are 1-based)
        candidates = [
            [v for v in range(1, n + 1) if v % i == 0 or i % v == 0]
            for i in range(1, n + 1)
        ]

        count = 0

        def place(position: int, used: int) -> None:
            nonlocal count
            if position > n:
                count += 1
                return
            for value in candidates[position - 1]:
                bit = 1 << (value - 1)
                if used & bit:
                    continue
                place(position + 1, used | bit)

        place(1, 0)
        return count


if __name__ == "__main__":
    data = stdin.read().split()
    n = int(data[0]) if data else 1
    print(Solution().countArrangement(n))
