package design.problem1357;

// Problem 1357 - Apply Discount Every n Orders
// Link: https://leetcode.com/problems/apply-discount-every-n-orders/
// Level: Medium

import java.util.HashMap;

public class Cashier {
    private final int n;
    private final int discount;
    private int orderCount;
    private final HashMap<Integer, Integer> price;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.orderCount = 0;

        this.price = new HashMap<>();

        for (int i = 0; i < products.length; i++) {
            price.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        orderCount++;
        double bill = 0;

        for (int i = 0; i < product.length; i++) {
            bill += price.get(product[i]) * amount[i];
        }

        if (orderCount % n == 0) {
            bill = bill * (100 - discount) / 100.0;
        }

        return bill;
    }
}
