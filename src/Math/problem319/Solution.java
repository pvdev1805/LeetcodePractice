package Math.problem319;

// Problem 319 - Bulb Switcher
// Link: https://leetcode.com/problems/bulb-switcher/
// Level: Medium

public class Solution {
    // #1. Mathematical Approach
    // Time Complexity: O(1)
    // Space Complexity: O(1)
    public int bulbSwitch(int n) {
        /**
         * The bulb at i(th) position will be toggled for every divisor of i.
         * Example 1: For bulb 12, there are 6 divisors: 1, 2, 3, 4, 6, 12. So it will be toggled 6 times: ON (round 1) -> OFF (round 2) -> ON (round 3) -> OFF (round 4) -> ON (round 6) -> OFF (round 12) (final state is OFF).
         * If we present the divisors in pairs, it would be like this: (1, 12), (2, 6), (3, 4). So the bulb will be toggled even number of times and will be OFF.
         * --> The bulb will be ON if it is toggled odd number of times, and OFF if it is toggled even number of times.
         * Example 2: For bulb 9, there are 3 divisors: 1, 3, 9. So it will be toggled 3 times: ON (round 1) -> OFF (round 3) -> ON (round 9) (final state is ON).
         * If we present the divisors in pairs, it would be like this: (1, 9), (3, 3). So the bulb will be toggled odd number of times and will be ON.
         * --> The (3, 3) pair is a perfect square. So the bulb will be ON if it is a perfect square, and OFF if it is not a perfect square.
         * Therefore, the number of bulbs that are ON after n rounds is equal to the number of perfect squares less than or equal to n, which is equal to the integer part of the square root of n.
         * Example 3: For n = 10, the perfect squares are 1, 4, 9. So the number of bulbs that are ON after 10 rounds is 3, which is equal to the integer part of the square root of 10 (3).
         * Example 4: For n = 25, the perfect squares are 1, 4, 9, 16, 25. So the number of bulbs that are ON after 25 rounds is 5, which is equal to the integer part of the square root of 25 (5).
         * Therefore, the final answer is the integer part of the square root of n, which can be calculated using the Math.sqrt() method in Java.
         */
        return (int) Math.sqrt(n);
    }
}
