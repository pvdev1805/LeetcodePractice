package Math.problem3842;

// Problem 3842 - Toggle Light Bulbs
// Link: https://leetcode.com/problems/toggle-light-bulbs/
// Level Easy

import java.util.*;

public class Solution {
    // #1. Using boolean Array Toggle
    // Time Complexity: O(N + 100), where N is the length of the input list
    // Space Complexity: O(100)
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] isOn = new boolean[101];

        for (int bulb : bulbs) {
            isOn[bulb] = !isOn[bulb];
        }

        List<Integer> result = new LinkedList<>();
        for (int i = 1; i <= 100; i++) {
            if (isOn[i]) {
                result.add(i);
            }
        }

        return result;
    }

    // #2. Using Frequency Array for Counting, Odd Means ON, Even Means OFF
    // Time Complexity: O(N + 100), where N is the length of the input list
    // Space Complexity: O(100)
    public List<Integer> toggleLightBulbs2(List<Integer> bulbs) {
        int[] freq = new int[101];

        for (int bulb : bulbs) {
            freq[bulb]++;
        }

        List<Integer> result = new LinkedList<>();
        for (int i = 1; i <= 100; i++) {
            if (freq[i] % 2 == 1) {
                result.add(i);
            }
        }

        return result;
    }

    // #3. Ordered Set Approach
    // Time Complexity: O(NlogN), where N is the length of the input list
    // Space Complexity: O(N)
    public List<Integer> toggleLightBulbs3(List<Integer> bulbs) {
        TreeSet<Integer> isOn = new TreeSet<>();

        for (int bulb : bulbs) {
            if (!isOn.remove(bulb)) isOn.add(bulb);
            ;
        }
        return new LinkedList<>(isOn);
    }

    // #4. Using HashMap Counting, then Sorting the Result
    // Time Complexity: O(N + DlogD), where N is the length of the input list and D is the number of distinct bulbs
    // Space Complexity: O(D)
    public List<Integer> toggleLightBulbs4(List<Integer> bulbs) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int b : bulbs) cnt.merge(b, 1, Integer::sum);

        List<Integer> ans = new ArrayList<>();
        for (Map.Entry<Integer, Integer> e : cnt.entrySet())
            if (e.getValue() % 2 == 1) ans.add(e.getKey());

        Collections.sort(ans);
        return ans;
    }
}
