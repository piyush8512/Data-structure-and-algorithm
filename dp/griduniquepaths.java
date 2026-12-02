// // // public class griduniquepaths {
    
// // // }

// //brute recursion
// // class Solution {
// //     private int solve(int row, int column, int m, int n) {
// //         if (row == m - 1 && column == n - 1) return 1;
// //         if (row >= m || column >= n) return 0;
// //         int downPaths = solve(row + 1, column, m, n);
// //         int rightPaths = solve(row, column + 1, m, n);
// //         return downPaths + rightPaths;
// //     }
 
// //     public int uniquePaths(int m, int n) {
// //         return solve(0, 0, m, n);
// //     }
// // }
// //tc: o(2^(m+n)) sc: o(m+n) due to recursive stack space
// //sc: o(1) if we don't consider recursive stack space

// //memoization
// class Solution {
//     private int solve(
//         int row,
//         int column,
//         int m,
//         int n,
//         int[][] d
//     ) {
//         if (row == m - 1 && column == n - 1) return 1;
//         if (row >= m || column >= n) return 0;
//         if (dp[row][column] != -1) return dp[row][column];
//         int downPaths = solve(row + 1, column, m, n, dp);
//         int rightPaths = solve(row, column + 1, m, n, dp);
//         dp[row][column] = downPaths + rightPaths;
//         return dp[row][column];
//     }

//     public int uniquePaths(int m, int n) {
//         int[][] dp = new int[m][n];
//         for (int[] gridRow : dp) {
//             Arrays.fill(gridRow, -1);
//         }
//         return solve(0, 0, m, n, dp);
//     }
// }
//tc: o(m*n) sc: o(m*n) due to dp array + o(m+n) due to recursive stack space



//tabulation