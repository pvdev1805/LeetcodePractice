package string.problem1844;

// Problem 1844 - Replace All Digits with Characters
// Link: https://leetcode.com/problems/replace-all-digits-with-characters/
// Level: Easy

public class Solution {
    // #1. Iterative Approach
    // Time Complexity: O(N)
    // Space Complexity: O(N)
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (i % 2 == 1) {
                char c = (char) (s.charAt(i - 1) + (s.charAt(i) - '0'));
                sb.append(c);
            } else {
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }

    // #2. In-place Approach
    // Time Complexity: O(N)
    // Space Complexity: O(N)
    public String replaceDigits2(String s) {
        char[] a = s.toCharArray();
        for (int i = 1; i < a.length; i += 2)
            a[i] = (char) (a[i] + a[i - 1] - '0');
        return new String(a);
    }
}
