//* 
// // public class houserobber {
    
// // }
// import java.util.Arrays;

// class Solution {

//     private int solve(int[] money, int i, int end, int[] dp) {
//         if (i > end) {
//             return 0;
//         }

//         if (dp[i] != -1) {
//             return dp[i];
//         }

//         int pick = money[i] + solve(money, i + 2, end, dp);
//         int notPick = solve(money, i + 1, end, dp);

//         return dp[i] = Math.max(pick, notPick);
//     }

//     public int houseRobber(int[] money) {
//         int n = money.length;

//         if (n == 1) {
//             return money[0];
//         }

//         // Case 1: Exclude the last house
//         int[] dp1 = new int[n];
//         Arrays.fill(dp1, -1);
//         int case1 = solve(money, 0, n - 2, dp1);

//         // Case 2: Exclude the first house
//         int[] dp2 = new int[n];
//         Arrays.fill(dp2, -1);
//         int case2 = solve(money, 1, n - 1, dp2);

//         return Math.max(case1, case2);
//     }
// }






//tabualtion

class Solution {

    private int solve(int[] money, int start, int end) {

        int n = end - start + 1;

        if (n == 1) return money[start];

        int[] dp = new int[n];

        // Base cases
        dp[0] = money[start];
        dp[1] = Math.max(money[start], money[start + 1]);

        // Bottom-up DP
        for (int i = 2; i < n; i++) {

            int pick = money[start + i] + dp[i - 2];

            int notPick = dp[i - 1];

            dp[i] = Math.max(pick, notPick);
        }

        return dp[n - 1];
    }

    public int houseRobber(int[] money) {

        int n = money.length;

        if (n == 1) return money[0];

        // Case 1: Exclude last house
        int case1 = solve(money, 0, n - 2);

        // Case 2: Exclude first house
        int case2 = solve(money, 1, n - 1);

        return Math.max(case1, case2);
    }
}

