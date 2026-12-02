// // // public class coinchangetwo {
    
// // // }



// // //recursion solution
// // class Solution {

// //     static final int MOD = 1_000_000_007;

// //     public int change(int amount, int[] coins) {
// //         return solve(0, amount, coins);
// //     }

// //     private int solve(int index, int amount, int[] coins) {

// //         // Exact amount formed
// //         if (amount == 0)  return 1;

// //         // No coins left or amount becomes negative
// //         if (index == coins.length || amount < 0) return 0;

// //         // 1. Take the current coin
// //         int take = solve(index, amount - coins[index], coins);

// //         // 2. Skip the current coin
// //         int skip = solve(index + 1, amount, coins);
// //         return (take + skip) % MOD;
// //     }
// // } 

// // public class coinchangetwo {
// //     public static void main(String[] args) {
// //         Solution solution = new Solution();
// //         int amount = 5;
// //         int[] coins = {1, 2, 5};
// //         int result = solution.change(amount, coins);
// //         System.out.println(result); // Output: 4
// //     }
// // }
// // //tc O(2^n) where n is the number of coins
// // // sc O(n) where n is the amount since we are using recursion stack



// //memoization solution
// class Solution {

//     public int change(int amount, int[] coins) {
//         Integer[][] dp = new Integer[coins.length][amount + 1];

//         return solve(0, amount, coins, dp);
//     }

//     private int solve(int index, int amount, int[] coins, Integer[][] dp) {

//         // We made exactly the required amount
//         if (amount == 0)  return 1;

//         // Invalid case
//         if (amount < 0 || index == coins.length) return 0;

//         // Already calculated
//         if (dp[index][amount] != null)  return dp[index][amount];
        
//         // Take current coin
//         int take = solve( index, amount - coins[index], coins, dp );

//         // Don't take current coin
//         int skip = solve(index + 1, amount, coins, dp);

//         // Store answer
//         dp[index][amount] = take + skip;

//         return dp[index][amount];
//     }
// }

// public class coinchangetwo {
//     public static void main(String[] args) {
//         Solution solution = new Solution();
//         int amount = 5;
//         int[] coins = {1, 2, 5};
//         int result = solution.change(amount, coins);
//         System.out.println(result); // Output: 4
//     }
// }
// //tc O(n*m) where n is the number of coins and m is the amount
// // sc O(n*m) where n is the number of coins and m is the amount since



//tabluation
class Solution {

    public int change(int amount, int[] coins) {

        int[] dp = new int[amount + 1];

        // One way to make amount 0:
        // choose nothing
        dp[0] = 1;

        for (int coin : coins) {

            for (int i = coin; i <= amount; i++) {

                dp[i] = dp[i] + dp[i - coin];
            }
        }

        return dp[amount];
    }
}

public class coinchangetwo {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int amount = 5;
        int[] coins = {1, 2, 5};
        int result = solution.change(amount, coins);
        System.out.println(result); // Output: 4
    }
}
//tc O(n*m) where n is the number of coins and m is the amount
// sc O(m) where m is the amount since we are using an array of size m