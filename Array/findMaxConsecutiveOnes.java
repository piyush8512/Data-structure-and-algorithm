// // // // class Solution {
// // // //     public int findMaxConsecutiveOnes(int[] nums) {
// // // //         int cnt = 0, maxi = 0;
// // // //         for (int i = 0; i < nums.length; i++) {
// // // //             if (nums[i] == 1) {
// // // //                 cnt++;
// // // //             } else {
// // // //                 cnt = 0;
// // // //             }
// // // //             maxi = Math.max(maxi, cnt);
// // // //         }
// // // //         return maxi;
// // // //     }
// // // // }

// // // // public class CountMaximumConsecutiveOnesinthearray {
// // // //     public static void main(String[] args) {
// // // //         int[] nums = { 1, 1, 0, 1, 1, 1 };
// // // //         Solution obj = new Solution();
// // // //         int ans = obj.findMaxConsecutiveOnes(nums);
// // // //         System.out.println("The maximum consecutive 1's are " + ans);
// // // //     }
// // // // }


// // // //bruteforce 
// // // class Solution {
// // //     public int findMaxConsecutiveOnes(int[] nums) {
// // //         int n = nums.length;
// // //         int maxLength = 0;

// // //         // Check every possible subarray.
// // //         for (int start = 0; start < n; start++) {
// // //             for (int end = start; end < n; end++) {
// // //                 boolean isValid = true;

// // //                 /*
// // //                  * Check whether the complete range
// // //                  * contains only 1s.
// // //                  */
// // //                 for (int index = start; index <= end; index++) {
// // //                     // A zero breaks the consecutive-ones range.
// // //                     if (nums[index] == 0) {
// // //                         isValid = false;
// // //                         break;
// // //                     }
// // //                 }

// // //                 // Update the answer only for an all-ones range.
// // //                 if (isValid) {
// // //                     maxLength = Math.max(maxLength, end - start + 1);
// // //                 }
// // //             }
// // //         }

// // //         return maxLength;
// // //     }
// // // }

// // // public class Main {
// // //     public static void main(String[] args) {
// // //         int[] nums = {1, 1, 0, 1, 1, 1};

// // //         Solution solution = new Solution();
// // //         System.out.println(solution.findMaxConsecutiveOnes(nums));
// // //     }
// // // }


// // //tc : O(n3) sc : O(1)


// // //better approach 
// // class Solution {
// //     public int findMaxConsecutiveOnes(int[] nums) {
// //         int n = nums.length;
// //         int maxLength = 0;

// //         for (int start = 0; start < n; start++) {
// //             if (nums[start] == 0) {
// //                 continue;
// //             }
// //             int currentLength = 0;
// //             for (int end = start; end < n; end++) {
// //                 if (nums[end] == 0) {
// //                     break;
// //                 }
// //                 currentLength++;
// //                 maxLength = Math.max(maxLength, currentLength);
// //             }
// //         }
// //         return maxLength;
// //     }
// // }

// //tc : O(n2) sc : O(1)


// //optmial approach 

// class Solution {
//     public int findMaxConsecutiveOnes(int[] nums) {
//         int currentCount = 0;
//         int maxCount = 0;
//         for (int num : nums) {
//             if (num == 1) {
//                 currentCount++;
//                 maxCount = Math.max(maxCount, currentCount);
//             }
//             else {
//                 currentCount = 0;
//             }
//         }
//         return maxCount;
//     }
// }

// //tc : O(n) sc : O(1)