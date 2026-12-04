package string.problem3884;

// Problem 3884 - First Matching Character From Both Ends
// Link: https://leetcode.com/problems/first-matching-character-from-both-ends/
// Level: Easy

public class Solution {
    // #1. Iterative Approach
    // Time Complexity: O(N)
    // Space Complexity: O(1)
    public int firstMatchingIndex(String s) {
        int n = s.length();
        int mid = n / 2;
        for(int i = 0; i <= mid; i++){
            if(s.charAt(i) == s.charAt(n - 1 - i)){
                return i;
            }
        }
        return -1;
    }

    // #2. Two Pointer Approach
    // Time Complexity: O(N)
    // Space Complexity: O(1)
    public int firstMatchingIndex2(String s) {
        int left = 0;
        int right = s.length() - 1;
        while(left <= right){
            if(s.charAt(left) == s.charAt(right)){
                return left;
            }
            left++;
            right--;
        }
        return -1;
    }
}
