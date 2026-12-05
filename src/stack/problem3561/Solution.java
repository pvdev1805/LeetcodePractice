package stack.problem3561;

// Problem 3561 - Resulting String After Adjacent Removals
// Link: https://leetcode.com/problems/resulting-string-after-adjacent-removals/
// Level: Medium

public class Solution {
    // #1. Stack Approach (Using StringBuilder)
    // Time Complexity: O(N)
    // Space Complexity: O(N)
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder(s.length());
        for (char c : s.toCharArray()) {
            int len = sb.length();
            if (len > 0 && isConsecutive(sb.charAt(len - 1), c)) {
                sb.deleteCharAt(len - 1);
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    // #2. Stack Approach (Using Character Array)
    // Time Complexity: O(N)
    // Space Complexity: O(N)
    public String resultingString2(String s) {
        int n = s.length();
        char[] stack = new char[n];
        int len = 0;

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            if (len > 0 && isConsecutive(stack[len - 1], c)) {
                len--;
            } else {
                stack[len] = c;
                len++;
            }
        }
        return new String(stack, 0, len);
    }

    private boolean isConsecutive(char a, char b) {
        int diff = Math.abs(a - b);
        // a and b are consecutive if their ASCII values differ by 1 (e.g., 'a' and 'b') or by 25 (e.g., 'a' and 'z')
        return diff == 1 || diff == 25;
    }
}
