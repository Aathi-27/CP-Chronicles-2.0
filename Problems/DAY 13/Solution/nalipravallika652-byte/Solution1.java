/*
 * Problem: Beautiful Arrangement (Day 13 - Problem 1)
 *
 * Approach:
 * We use backtracking to build all valid permutations position by position (from 1 to n).
 * We maintain a boolean array `visited` to keep track of which numbers from 1 to n
 * have already been placed in the current arrangement.
 * For each position `pos`, we try every unused number `num` (1 to n).
 * If `num % pos == 0` or `pos % num == 0`, we place `num` at `pos`, mark it as visited,
 * and recursively fill the next position (`pos + 1`).
 * Once `pos > n`, we have formed one valid beautiful arrangement, so we increment `count`.
 * After the recursive call returns, we backtrack by marking `num` as unvisited.
 *
 * Time Complexity: O(k), where k is the number of valid beautiful arrangements.
 * (In the worst case it is bounded by O(n!), but pruning invalid branches makes it much faster for n <= 15.)
 * Space Complexity: O(n), for the `visited` array and the recursion call stack depth.
 */
class Solution {
    private int count = 0;

    public int countArrangement(int n) {
        boolean[] visited = new boolean[n + 1];
        backtrack(n, 1, visited);
        return count;
    }

    private void backtrack(int n, int pos, boolean[] visited) {
        // Base case: all positions from 1 to n are filled validly
        if (pos > n) {
            count++;
            return;
        }

        // Try placing each unused number at the current position `pos`
        for (int num = 1; num <= n; num++) {
            if (!visited[num] && (num % pos == 0 || pos % num == 0)) {
                visited[num] = true;              // Choose
                backtrack(n, pos + 1, visited);   // Explore
                visited[num] = false;             // Undo (Backtrack)
            }
        }
    }
}
