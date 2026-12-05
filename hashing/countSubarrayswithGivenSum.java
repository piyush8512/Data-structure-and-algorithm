// // // // public class countSubarrayswithGivenSum {
    
// // // // }

// // // class Solution {
// // //     public long subarraySum(int[] nums, int target) {
// // //         int n = nums.length;
// // //         if (n == 0) return 0;
// // //         long count = 0;
// // //         for (int start = 0; start < n; start++) {
// // //             for (int end = start; end < n; end++) {
// // //                 long currentSum = 0;
// // //                 for (int index = start; index <= end; index++) {
// // //                     currentSum += nums[index];
// // //                 }
// // //                 if (currentSum == target) {
// // //                     count++;
// // //                 }
// // //             }
// // //         }
// // //         return count;
// // //     }
// // // }

// // // // Time Complexity: O(n^3) due to three nested loops
// // // // Space Complexity: O(1) as we are using a constant amount of extra space.



// // class Solution {
// //     public int subarraySum(int[] nums, int k) {
// //         int n = nums.length;
// //         if (n == 0) return 0;
// //         int count = 0;
// //         for (int start = 0; start < n; start++) {
// //             int currentSum = 0;
// //             for (int end = start; end < n; end++) {
// //                 currentSum += nums[end];
// //                 if (currentSum == k) {
// //                     count++;
// //                 }
// //             }
// //         }
// //         return count;
// //     }
// // }

// //tcc: O(n^2) due to two nested loops
// //scc: O(1) as we are using a constant amount of extra space.





// import java.util.*;

// class Solution {
//     public int subarraySum(int[] nums, long k) {
//         Map<Long, Long> prefixCount = new HashMap<>();
//         prefixCount.put(0L, 1L);
//         long prefixSum = 0;
//         long count = 0;
//         for (int value : nums) {
//             prefixSum += value;
//             long neededSum = prefixSum - k;
//             count += prefixCount.getOrDefault(neededSum, 0L);
//             prefixCount.put(
//                 prefixSum,
//                 prefixCount.getOrDefault(prefixSum, 0L) + 1
//             );
//         }
//         return (int) count;
//     }
// }


//sc: O(n) due to the hashmap storing prefix sums
//tc: O(n) as we traverse the array once