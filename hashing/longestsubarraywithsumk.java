// // // // package hashing;

// // // // public class longestsubarraywithsumk {
    
// // // // }

// // // class Solution {
// // //     public int longestSubarray(int[] nums, int k) {
// // //         int n = nums.length;
// // //         int maxLength = 0;
// // //         for (int left = 0; left < n; left++) {
// // //             int sum = 0;
// // //             for (int right = left; right < n; right++) {
// // //                 sum += nums[right];
// // //                 if (sum == k) {
// // //                     maxLength = Math.max(
// // //                         maxLength,
// // //                         right - left + 1
// // //                     );
// // //                 }
// // //             }
// // //         }
// // //         return maxLength;
// // //     }
// // // }

// // // // TC- O(n^2) = for traversing array and  SC- O(1)



// // //better solution
// // class Solution {
// //     public int longestSubarray(int[] nums, int k) {
// //         int n = nums.length;
// //         Map<Integer, Integer> preSumMap = new TreeMap<>();
// //         int sum = 0;
// //         int maxLen = 0;
// //         for (int i = 0; i < n; i++) {
// //             sum += nums[i];
// //             if (sum == k) {
// //                 maxLen = Math.max(maxLen, i + 1);
// //             }
// //             int rem = sum - k;
// //             if (preSumMap.containsKey(rem)) {
// //                 maxLen = Math.max(
// //                     maxLen,
// //                     i - preSumMap.get(rem)
// //                 );
// //             }
// //             if (!preSumMap.containsKey(sum)) {
// //                 preSumMap.put(sum, i);
// //             }
// //         }
// //         return maxLen;
// //     }
// // }

// //tc - O(n) = for traversing array and  SC- O(n) for storing prefix sum in map


// //optmized solution sliding window
// class Solution {
//     public int longestSubarray(int[] nums, int k) {
//         int n = nums.length;
//         int maxLen = 0;
//         int left = 0, right = 0;
//         long sum = nums[0];
//         while (right < n) {
//             while (left <= right && sum > k) {
//                 sum -= nums[left];
//                 ++left;
//             }
//             if (left <= right && sum == k) {
//                 maxLen = Math.max(maxLen, right - left + 1);
//             }
//             ++right;
//             if (right < n) {
//                 sum += nums[right];
//             }
//         }
//         return maxLen;
//     }
// }
// //tc - O(n) = for traversing array and  SC- O(1)