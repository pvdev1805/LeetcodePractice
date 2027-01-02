package string.problem1796;

// Problem 1796 - Second Largest Digit in a String
// Link: https://leetcode.com/problems/second-largest-digit-in-a-string/
// Level: Easy

public class Solution {
    // #1. Iterative Approach
    // Time Complexity: O(N), where N is the length of the input string
    // Space Complexity: O(1)
    public int secondHighest(String s) {
        int n = s.length();
        int max1 = -1, max2 = -1;
        for(int i = 0; i < n; i++){
            char c = s.charAt(i);
            if(c >= '0' && c <= '9'){
                int digit = c - '0';
                if(digit > max1){
                    max2 = max1;
                    max1 = digit;
                } else if (digit < max1 && digit > max2){
                    max2 = digit;
                }
            }
        }

        return max2;
    }
}
