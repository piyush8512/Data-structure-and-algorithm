// // // public class Ninjatraining {
    
// // // }


// // //recurstion solution


// // class Solution {
// //     // Finds the best score for one recursive state.
// //     private int solve(int day, int last, int[][] points) {
// //         // Stop at day zero because no earlier day remains.
// //         if (day == 0) {
// //             int best = 0;

// //             // Check every activity to find the best valid start.
// //             for (int activity = 0; activity < 3; activity++) {
// //                 // Skip the blocked activity to prevent repetition.
// //                 if (activity != last) {
// //                     // Keep the strongest allowed first-day score.
// //                     best = Math.max(best, points[0][activity]);
// //                 }
// //             }

// //             // Return the best valid score for the first day.
// //             return best;
// //         }

// //         int best = 0;

// //         // Explore every activity because each choice can win.
// //         for (int activity = 0; activity < 3; activity++) {
// //             // Skip the blocked activity to preserve validity.
// //             if (activity != last) {
// //                 // Add the chosen score to the earlier schedule.
// //                 int candidate = points[day][activity] + solve(day - 1, activity, points);
// //                 // Keep the largest complete valid total.
// //                 best = Math.max(best, candidate);
// //             }
// //         }

// //         // Return the strongest schedule for the state.
// //         return best;
// //     }

// //     // Returns the maximum merit points for all days.
// //     public int ninjaTraining(int[][] points) {
// //         int n = points.length;

// //         // Sentinel three leaves the final day unrestricted.
// //         return solve(n - 1, 3, points);
// //     }
// // }

// // // Driver code
// // public class Ninjatraining {
// //     public static void main(String[] args) {
// //         int[][] points = {{1, 2, 5}, {3, 1, 1}, {3, 3, 3}};
// //         Solution obj = new Solution();
// //         System.out.println(obj.ninjaTraining(points));
// //     }
// // }


// import java.util.*;

// class Solution {
//     // Finds and stores the best score for one state.
//     private int solve(
//         int day,
//         int last,
//         int[][] points,
//         int[][] dp
//     ) {
//         // Reuse a saved answer to avoid repeated work.
//         if (dp[day][last] != -1) {
//             return dp[day][last];
//         }

//         // Stop at day zero because no earlier day remains.
//         if (day == 0) {
//             int best = 0;

//             // Check every activity to find the best valid start.
//             for (int activity = 0; activity < 3; activity++) {
//                 // Skip the blocked activity to prevent repetition.
//                 if (activity != last) {
//                     // Keep the strongest allowed first-day score.
//                     best = Math.max(best, points[0][activity]);
//                 }
//             }

//             // Store the base answer for later cache hits.
//             dp[day][last] = best;
//             return dp[day][last];
//         }

//         int best = 0;

//         // Explore every activity because each choice can win.
//         for (int activity = 0; activity < 3; activity++) {
//             // Skip the blocked activity to preserve validity.
//             if (activity != last) {
//                 // Add the chosen score to the cached subproblem.
//                 int candidate = points[day][activity]
//                               + solve(day - 1, activity, points, dp);

//                 // Keep the largest complete valid total.
//                 best = Math.max(best, candidate);
//             }
//         }

//         // Store the completed state before returning.
//         dp[day][last] = best;
//         return dp[day][last];
//     }

//     // Returns the maximum merit points for all days.
//     public int ninjaTraining(int[][] points) {
//         int n = points.length;

//         // Minus one marks every state as uncalculated.
//         int[][] dp = new int[n][4];

//         // Fill every row because Java starts with zeroes.
//         for (int[] row : dp) {
//             Arrays.fill(row, -1);
//         }

//         // Sentinel three leaves the final day unrestricted.
//         return solve(n - 1, 3, points, dp);
//     }
// }

// // Driver code
// public class Ninjatraining {
//     public static void main(String[] args) {
//         int[][] points = {{1, 2, 5}, {3, 1, 1}, {3, 3, 3}};
//         Solution obj = new Solution();
//         System.out.println(obj.ninjaTraining(points));
//     }
// }


//tabulation
class Solution {
    // Returns the maximum merit points with tabulation.
    public int ninjaTraining(int[][] points) {
        int n = points.length;

        // Four columns preserve every forbidden choice.
        int[][] dp = new int[n][4];

        // Build the base row from valid first-day choices.
        dp[0][0] = Math.max(points[0][1], points[0][2]);
        dp[0][1] = Math.max(points[0][0], points[0][2]);
        dp[0][2] = Math.max(points[0][0], points[0][1]);
        dp[0][3] = Math.max(
            points[0][0],
            Math.max(points[0][1], points[0][2])
        );

        // Move forward because every earlier row is ready.
        for (int day = 1; day < n; day++) {
            // Calculate all four forbidden-activity states.
            for (int last = 0; last < 4; last++) {
                // Try every activity because any choice can win.
                for (int activity = 0; activity < 3; activity++) {
                    // Skip repetition to keep the schedule valid.
                    if (activity != last) {
                        // Add the score to the matching prior state.
                        int candidate = points[day][activity]
                                      + dp[day - 1][activity];

                        // Keep the largest total for the state.
                        dp[day][last] = Math.max(
                            dp[day][last], candidate
                        );
                    }
                }
            }
        }

        // Sentinel three represents no final restriction.
        return dp[n - 1][3];
    }
}

// Driver code
public class Ninjatraining {
    public static void main(String[] args) {
        int[][] points = {{1, 2, 5}, {3, 1, 1}, {3, 3, 3}};
        Solution obj = new Solution();
        System.out.println(obj.ninjaTraining(points));
    }
}