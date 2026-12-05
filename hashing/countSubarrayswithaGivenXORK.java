// // // // public class countSubarrayswithaGivenXORK {
    
// // // // }

// // // class Solution {
// // //     public long countSubarraysWithXor(int[] nums, int k) {
// // //         int n = nums.length;
// // //         if (n == 0) return 0;
// // //         long count = 0;
// // //         for (int start = 0; start < n; start++) {
// // //             for (int end = start; end < n; end++) {
// // //                 int currentXor = 0;
// // //                 for (int index = start; index <= end; index++) {
// // //                     currentXor ^= nums[index];
// // //                 }
// // //                 if (currentXor == k) {
// // //                     count++;
// // //                 }
// // //             }
// // //         }
// // //         return count;
// // //     }
// // // }

// // // //tc: O(n^3)
// // // //sc: O(1)


// // //better
// // class Solution {
// //     public long countSubarraysWithXor(int[] nums, int k) {
// //         int n = nums.length;
// //         if (n == 0) {
// //             return 0;
// //         }
 
// //         long count = 0;
 
// //         for (int start = 0; start < n; start++) {
// //             int currentXor = 0;
 
// //             /*
// //              * Extend the current range one element
// //              * at a time and reuse its previous XOR.
// //              */
// //             for (int end = start; end < n; end++) {
// //                 currentXor ^= nums[end];
 
// //                 // Count every subarray whose XOR equals k.
// //                 if (currentXor == k) {
// //                     count++;
// //                 }
// //             }
// //         }
 
// //         return count;
// //     }
// // }

// //hashmap
// import java.util.*;

// class Solution {
//     public long countSubarraysWithXor(int[] nums, int k) {
//         Map<Integer, Long> prefixCount = new HashMap<>();
//         prefixCount.put(0, 1L);
//         int prefixXor = 0;
//         long count = 0;
//         for (int value : nums) {
//             prefixXor ^= value;
//             int neededXor = prefixXor ^ k;
//             if (prefixCount.containsKey(neededXor)) {
//                 count += prefixCount.get(neededXor);
//             }
//             prefixCount.put(
//                 prefixXor,
//                 prefixCount.getOrDefault(prefixXor, 0L) + 1
//             );
//         }
//         return count;
//     }
// }

// //tc: O(n)
// //sc: O(n)