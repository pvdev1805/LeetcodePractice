package Greedy.problem2086;

// Problem 2086 - Minimum Number of Food Buckets to Feed the Hamsters
// Link: https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/
// Level: Medium

public class Solution {
    // #1. Greedy Approach
    // Time Complexity: O(N), where N is the length of the input string
    // Space Complexity: O(1)
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            // Case 1: If the current character is '.', we can skip it as it doesn't require a bucket
            if (hamsters.charAt(i) == '.') {
                continue;
            }

            // Case 2: If the current character is 'H', we need to place a bucket
            if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                ++buckets;
                i += 2; // Buckets placed at i+1 also feeds the hamster at i+2, so we can skip it
            } else if (i > 0 && hamsters.charAt(i - 1) == '.') {
                ++buckets; // Buckets placed at i-1 feeds the hamster at i
            } else {
                return -1; // No available position to place a bucket for the hamster at i
            }
        }

        return buckets;
    }
}
