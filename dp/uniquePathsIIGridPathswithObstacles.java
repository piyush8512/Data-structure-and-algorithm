// // // // // public class uniquePathsIIGridPathswithObstacles {
    
// // // // // }

// // // // class Solution {
// // // //     private int solve(int row, int col, int[][] matrix) {
// // // //         if (row < 0 || col < 0) return 0;
// // // //         if (matrix[row][col] == 1) return 0;
// // // //         if (row == 0 && col == 0) return 1;

// // // //         int fromAbove = solve(row - 1, col, matrix);
// // // //         int fromLeft = solve(row, col - 1, matrix);
// // // //         return fromAbove + fromLeft;
// // // //     }

// // // //     public int uniquePathsWithObstacles(int[][] matrix) {
// // // //         int rows = matrix.length;
// // // //         int cols = matrix[0].length;
// // // //         return solve(rows - 1, cols - 1, matrix);
// // // //     }
// // // // }//tc: O(2^(m+n)) where m is the number of rows and n is the number of columns in the matrix. This is because for each cell, we have two choices: move from above or move from left, leading to an exponential number of recursive calls.
// // // //sc: O(m+n) for the recursion stack, where m is the number of rows and n is the number of columns in the matrix. The maximum depth of the recursion tree can go up to m+n in the worst case.


// // // //memozationa
// // // import java.util.*;

// // // class Solution {
// // //     // Counts paths and stores completed states.
// // //     private int solve(int row, int col, int[][] grid, int[][] dp) {
// // //         // Rejects positions outside the grid.
// // //         if (row < 0 || col < 0) {
// // //             return 0;
// // //         }

// // //         // Rejects paths entering an obstacle.
// // //         if (grid[row][col] == 1) {
// // //             return 0;
// // //         }

// // //         // Counts the open starting cell as one path.
// // //         if (row == 0 && col == 0) {
// // //             return 1;
// // //         }

// // //         // Reuses a previously calculated path count.
// // //         if (dp[row][col] != -1) {
// // //             return dp[row][col];
// // //         }

// // //         // Counts paths arriving from the cell above.
// // //         int fromAbove = solve(row - 1, col, grid, dp);

// // //         // Counts paths arriving from the cell on the left.
// // //         int fromLeft = solve(row, col - 1, grid, dp);

// // //         // Stores the sum to avoid repeated work.
// // //         dp[row][col] = fromAbove + fromLeft;
// // //         return dp[row][col];
// // //     }

// // //     // Returns the number of obstacle-free paths.
// // //     public int uniquePathsWithObstacles(int[][] grid) {
// // //         int rows = grid.length;
// // //         int cols = grid[0].length;
// // //         int[][] dp = new int[rows][cols];

// // //         // Marks every state as uncalculated.
// // //         for (int row = 0; row < rows; row++) {
// // //             Arrays.fill(dp[row], -1);
// // //         }

// // //         // Starts from the destination for the full grid.
// // //         return solve(rows - 1, cols - 1, grid, dp);
// // //     }
// // // }

// // // // Driver code
// // // public class Main {
// // //     public static void main(String[] args) {
// // //         int[][] grid = {
// // //             {0, 0, 0},
// // //             {0, 1, 0},
// // //             {0, 0, 0}
// // //         };

// // //         Solution obj = new Solution();

// // //         System.out.println(obj.uniquePathsWithObstacles(grid));
// // //     }
// // // }
// // //tc: O(m*n) where m is the number of rows and n is the number of columns in the grid. Each cell is computed once and stored in the dp array, leading to a linear time complexity relative to the number of cells.
// // //sc: O(m*n) for the dp array, where m is the number of rows


// // //tabulation
// // import java.util.*;

// // class Solution {
// //     // Returns the path count through tabulation.
// //     public int uniquePathsWithObstacles(int[][] grid) {
// //         int rows = grid.length;
// //         int cols = grid[0].length;
// //         int[][] dp = new int[rows][cols];

// //         // Processes cells after predecessor states are ready.
// //         for (int row = 0; row < rows; row++) {
// //             for (int col = 0; col < cols; col++) {
// //                 // Keeps every blocked state unreachable.
// //                 if (grid[row][col] == 1) {
// //                     dp[row][col] = 0;
// //                     continue;
// //                 }

// //                 // Initializes the only path at the starting cell.
// //                 if (row == 0 && col == 0) {
// //                     dp[row][col] = 1;
// //                     continue;
// //                 }

// //                 int fromAbove = 0;
// //                 int fromLeft = 0;

// //                 // Reads the predecessor above only inside the grid.
// //                 if (row > 0) {
// //                     fromAbove = dp[row - 1][col];
// //                 }

// //                 // Reads the predecessor left only inside the grid.
// //                 if (col > 0) {
// //                     fromLeft = dp[row][col - 1];
// //                 }

// //                 // Adds both valid predecessor groups.
// //                 dp[row][col] = fromAbove + fromLeft;
// //             }
// //         }

// //         return dp[rows - 1][cols - 1];
// //     }
// // }

// // // Driver code
// // public class Main {
// //     public static void main(String[] args) {
// //         int[][] grid = {
// //             {0, 0, 0},
// //             {0, 1, 0},
// //             {0, 0, 0}
// //         };

// //         Solution obj = new Solution();

// //         System.out.println(obj.uniquePathsWithObstacles(grid));
// //     }
// // }

// //tc: O(m*n) where m is the number of rows and n is the number of columns in the grid. Each cell is computed once and stored in the dp array, leading to a linear time complexity relative to the number of cells.
// //sc: O(m*n) for the dp array, where m is the number of rows



// //space optimization
// import java.util.*;

// class Solution {
//     // Returns the number of paths with one-dimensional storage.
//     public int uniquePathsWithObstacles(int[][] grid) {
//         int rows = grid.length;
//         int cols = grid[0].length;
//         int[] dp = new int[cols];

//         // Processes rows while reusing the same column states.
//         for (int row = 0; row < rows; row++) {
//             for (int col = 0; col < cols; col++) {
//                 // Clears every blocked column state.
//                 if (grid[row][col] == 1) {
//                     dp[col] = 0;
//                     continue;
//                 }

//                 // Initializes the only path at the starting cell.
//                 if (row == 0 && col == 0) {
//                     dp[col] = 1;
//                     continue;
//                 }

//                 int fromAbove = dp[col];
//                 int fromLeft = 0;

//                 // Reads the active-row value from the left.
//                 if (col > 0) {
//                     fromLeft = dp[col - 1];
//                 }

//                 // Calculates current from above and left.
//                 int current = fromAbove + fromLeft;

//                 // Shifts the column state to the active row.
//                 dp[col] = current;
//             }
//         }

//         return dp[cols - 1];
//     }
// }

// // Driver code
// public class Main {
//     public static void main(String[] args) {
//         int[][] grid = {
//             {0, 0, 0},
//             {0, 1, 0},
//             {0, 0, 0}
//         };

//         Solution obj = new Solution();

//         System.out.println(obj.uniquePathsWithObstacles(grid));
//     }
// }

//tc: O(m*n) where m is the number of rows and n is the number of columns in the grid. Each cell is computed once, leading to a linear time complexity relative to the number of cells.
//sc: O(n) for the dp array, where n is the number of columns in