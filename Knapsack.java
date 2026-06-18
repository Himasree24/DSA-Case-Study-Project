import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Knapsack {

    public static List<Integer> knapsack01(int[] weights, int[] values, int W) {
        int n = weights.length;
        int[][] dp = new int[n + 1][W + 1];

        // 1. Fill the dynamic programming table
        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= W; w++) {
                if (weights[i - 1] > w) {
                    dp[i][w] = dp[i - 1][w];
                } else {
                    dp[i][w] = Math.max(
                        dp[i - 1][w],
                        dp[i - 1][w - weights[i - 1]] + values[i - 1]
                    );
                }
            }
        }

        // 2. Trace back to find chosen items
        List<Integer> chosen = new ArrayList<>();
        int w = W;

        for (int i = n; i > 0; i--) {
            if (dp[i][w] != dp[i - 1][w]) {
                chosen.add(i); // Adds the 1-based index of the item
                w -= weights[i - 1];
            }
        }

        // 3. Reverse to return items in ascending order
        Collections.reverse(chosen);
        return chosen;
    }

    public static void main(String[] args) {
        // Sample inputs to test the function
        int[] weights = {10, 20, 30};
        int[] values = {60, 100, 120};
        int capacity = 50;

        List<Integer> result = knapsack01(weights, values, capacity);

        System.out.println("Chosen item numbers (1-based index): " + result);
    }
}
