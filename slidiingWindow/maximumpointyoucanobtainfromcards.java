// // // // // public class maximumpointyoucanobtainfromcards {
    
// // // // // }


// // class Solution {

// //     public int maxScore(int[] cardPoints, int k) {
// //         int n = cardPoints.length;
// //         if (k < 0 || k > n) return -1;
// //         if (k == 0) return 0;
// //         if (k == n) {
// //             int total = 0;
// //             for (int value : cardPoints) {
// //                 total += value;
// //             }
// //             return total;
// //         }

// //         int maxScore = Integer.MIN_VALUE;

// //         for (int leftCount = 0; leftCount <= k; leftCount++) {
// //             int rightCount = k - leftCount;
// //             int currentScore = 0;

// //             for (int i = 0; i < leftCount; i++) {
// //                 currentScore += cardPoints[i];
// //             }

// //             for (int i = 0; i < rightCount; i++) {
// //                 currentScore += cardPoints[n - 1 - i];
// //             }

// //             if (currentScore > maxScore) {
// //                 maxScore = currentScore;
// //             }
// //         }
// //         return maxScore;
// //     }
// // }

// // public class maximumpointyoucanobtainfromcards {
// //     public static void main(String[] args) {
// //         int[] cardPoints = {1, 2, 3, 4, 5, 6, 1};
// //         int k = 3;
// //         Solution solution = new Solution();
// //         System.out.println(
// //             solution.maxScore(cardPoints, k)
// //         );
// //     }
// // }

// // //tc: O(k^2)
// // //sc: O(1)

// // // // //bruteforcesolution
// // // // class Solution {
// // // //     public int maxScore(int[] cardPoints, int k) {
// // // //         int n = cardPoints.length;
// // // //         int maxSum = 0;
// // // //         for (int i = 0; i <= k; i++) {
// // // //             int tempSum = 0;
// // // //             for (int j = 0; j < i; j++) {
// // // //                 tempSum += cardPoints[j];
// // // //             }
// // // //             for (int j = 0; j < k - i; j++) {
// // // //                 tempSum += cardPoints[n - 1 - j];
// // // //             }
// // // //             maxSum = Math.max(maxSum, tempSum);
// // // //         }
// // // //         return maxSum;
// // // //     }
// // // // }

// // // // public class maximumpointyoucanobtainfromcards {
// // // //     public static void main(String[] args) {
// // // //         Solution sol = new Solution();
// // // //         int[] cards = {1, 2, 3, 4, 5, 6, 1};
// // // //         int k = 3;
// // // //         System.out.println(sol.maxScore(cards, k));
// // // //     }
// // // // }
// // //output: 12


// // // //tc: O(k^2)
// // // //sc: O(1)



// //better approach
// class Solution {
//     public int maxScore(int[] cardPoints, int k) {
//         int n = cardPoints.length;
//         if (k < 0 || k > n)  return -1;
//         if (k == 0)  return 0;

//         if (k == n) {
//             int total = 0;
//             for (int value : cardPoints) {
//                 total += value;
//             }
//             return total;
//         }

//         int[] leftSum = new int[k + 1];
//         int[] rightSum = new int[k + 1];

//         for (int i = 1; i <= k; i++) {
//             leftSum[i] = leftSum[i - 1] + cardPoints[i - 1];
//         }

//         for (int i = 1; i <= k; i++) {
//             rightSum[i] = rightSum[i - 1] + cardPoints[n - i];
//         }

//         int maxScore = Integer.MIN_VALUE;

//         for (int leftCount = 0; leftCount <= k; leftCount++) {
//             int rightCount = k - leftCount;

//             int currentScore = leftSum[leftCount] + rightSum[rightCount];

//             if (currentScore > maxScore) {
//                 maxScore = currentScore;
//             }
//         }
//         return maxScore;
//     }
// }

// public class maximumpointyoucanobtainfromcards {
//     public static void main(String[] args) {
//         int[] cardPoints = {1, 2, 3, 4, 5, 6, 1};
//         int k = 3;

//         Solution solution = new Solution();

//         System.out.println(
//             solution.maxScore(cardPoints, k)
//         );
//     }
// }

// //tc: O(k)
// //sc: O(k)


// // // //optmal solution
// // // class Solution {
// // //     public int maxScore(int[] cardPoints, int k) {
// // //         int n = cardPoints.length;
// // //         int total = 0;
// // //         for (int i = 0; i < k; i++) {
// // //             total += cardPoints[i];
// // //         }
// // //         int maxPoints = total;
// // //         for (int i = 0; i < k; i++) {
// // //             total -= cardPoints[k - 1 - i];
// // //             total += cardPoints[n - 1 - i];
// // //             maxPoints = Math.max(maxPoints, total);
// // //         }
// // //         return maxPoints;
// // //     }
// // // }
 
// // // public class maximumpointyoucanobtainfromcards {
// // //     public static void main(String[] args) {
// // //         int[] cards = {1, 2, 3, 4, 5, 6, 1};
// // //         int k = 3;
// // //         Solution sol = new Solution();
// // //         System.out.println(sol.maxScore(cards, k));
// // //     }
// // // }


// // //tc: O(k)
// // //sc: O(1)


// ///optmimal solution
// /// class Solution {

//     // Finds the maximum score by shifting selections between both ends.
// public int maxScore(int[] cardPoints, int k) {
//         int n = cardPoints.length;
//         if (k < 0 || k > n)  return -1;
//         if (k == 0) return 0;
//         if (k == n) {
//             int total = 0;
//             for (int value : cardPoints) {
//                 total += value;
//             }
//             return total;
//         }

//         int currentScore = 0;

//         for (int i = 0; i < k; i++) {
//             currentScore += cardPoints[i];
//         }

//         int maxScore = currentScore;
//         int rightIndex = n - 1;

//         for (int leftIndex = k - 1; leftIndex >= 0; leftIndex--) {
//             currentScore -= cardPoints[leftIndex];
//             currentScore += cardPoints[rightIndex];
//             rightIndex--;

//             // Keep the best score after each new split.
//             if (currentScore > maxScore) {
//                 maxScore = currentScore;
//             }
//         }

//         return maxScore;
//     }


// public class maximumpointyoucanobtainfromcards {
//     public static void main(String[] args) {
//         int[] cardPoints = {1, 2, 3, 4, 5, 6, 1};
//         int k = 3;

//         Solution solution = new Solution();

//         System.out.println(
//             solution.maxScore(cardPoints, k)
//         );
//     }
// }


