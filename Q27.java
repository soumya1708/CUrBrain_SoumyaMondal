import java.util.Scanner;

public class Q27 {
    public static boolean hasBookBudgetPair(int[] prices, int budget) {
        int left = 0;
        int right = prices.length - 1;

        while (left < right) {
            long sum = (long) prices[left] + prices[right];
            if (sum == budget) {
                return true;
            } else if (sum < budget) {
                left++;
            } else {
                right--;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();
        int[] prices = new int[n];
        for (int i = 0; i < n; i++) {
            prices[i] = sc.nextInt();
        }
        int budget = sc.nextInt();
        System.out.println(hasBookBudgetPair(prices, budget));
        sc.close();
    }
}
