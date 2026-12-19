package string.problem1961;

// Problem 1961 - Check If String Is a Prefix of Array
// Link: https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/
// Level: Easy

public class Solution {
    // #1. Iterative Approach
    // Time Complexity: O(min(N, M)), where N is the length of string s and M is the total length of all words in the array
    // Space Complexity: O(1)
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        int idx = 0;

        for (String word : words) {
            int m = word.length();
            if (m + idx > n) return false;

            for (int i = 0; i < m; i++) {
                if (s.charAt(idx) != word.charAt(i)) return false;
                idx++;
            }

            if (idx == n) return true;
        }

        return false;
    }

    // #2. String Concatenation Approach
    // Time Complexity: O(min(N, M)), where N is the length of string s and M is the total length of all words in the array
    // Space Complexity: O(M), where M is the total length of all words in the array
    public boolean isPrefixString2(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        for (String word : words) {
            sb.append(word);
            if (sb.toString().equals(s)) return true;
            if (sb.length() > s.length()) return false;
        }
        return false;
    }

    // #3. Using String.startsWith() Method
    // Time Complexity: O(min(N, M)), where N is the length of string s and M is the total length of all words in the array
    // Space Complexity: O(1)
    public boolean isPrefixString3(String s, String[] words) {
        int idx = 0;
        for (String word : words) {
            if (!s.startsWith(word, idx)) {
                return false;
            }
            idx += word.length();
            if (idx == s.length()) {
                return true;
            }
        }
        return false;
    }
}
