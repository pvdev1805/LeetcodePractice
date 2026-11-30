package design.problem1357;

// Problem 1357 - Apply Discount Every n Orders
// Link: https://leetcode.com/problems/apply-discount-every-n-orders/
// Level: Medium

public class Solution {
    public static void main(String[] args) {
        // Test case 1
        Cashier cashier1 = new Cashier(3, 50, new int[]{1, 2, 3, 4, 5}, new int[]{100, 200, 300, 400, 500});
        System.out.println(cashier1.getBill(new int[]{1, 2}, new int[]{1, 2})); // Output: 500.0
        System.out.println(cashier1.getBill(new int[]{3, 4}, new int[]{1, 2})); // Output: 1100.0
        System.out.println(cashier1.getBill(new int[]{5}, new int[]{1})); // Output: 250.0
        System.out.println(cashier1.getBill(new int[]{1, 2}, new int[]{1, 2})); // Output: 500.0

        System.out.println("-------------------");

        // Test case 2
        Cashier cashier2 = new Cashier(2, 25, new int[]{10, 20}, new int[]{1000, 2000});
        System.out.println(cashier2.getBill(new int[]{10}, new int[]{1})); // Output: 1000.0
        System.out.println(cashier2.getBill(new int[]{20}, new int[]{1})); // Output: 1500.0
    }
}
