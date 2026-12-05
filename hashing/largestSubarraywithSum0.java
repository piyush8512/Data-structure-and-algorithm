// // // public class largestSubarraywithSum0 {
    
// // // }
// // class Solution {
// //     public int maxLen(int[] arr) {
// //         final int n = arr.length;
// //         int maxLength = 0;
// //         for (int start = 0; start < n; start++) {
// //             long sum = 0;
// //             for (int end = start; end < n; end++) {
// //                 sum += arr[end];
// //                 if (sum == 0) {
// //                     maxLength = Math.max(maxLength, end - start + 1);
// //                 }
// //             }
// //         }
// //         return maxLength;
// //     }
// // }
// // //tc : O(n2) sc : O(1)


// //optmicla solution
// import java.util.HashMap;
// import java.util.Map;

// class Solution {
//     public int maxLen(int[] arr) {
//         Map<Long, Integer> sumMap = new HashMap<>();
//         sumMap.put(0L, -1);
//         long sum = 0;
//         int maxLength = 0;
//         for (int i = 0; i < arr.length; i++) {
//             sum += arr[i];
//             if (sumMap.containsKey(sum)) {
//                 maxLength = Math.max(
//                     maxLength,
//                     i - sumMap.get(sum)
//                 );
//             } else {
//                 sumMap.put(sum, i);
//             }
//         }
//         return maxLength;
//     }
// }

// //tc : O(n) sc : O(n)