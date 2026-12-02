// // // // public class SecondLargestElementInAnArraySorting {
    
// // // // }

// // // import java.util.Arrays;

// // // class Solution {
// // //     public int secondLargest(int[] nums) {
// // //         int n = nums.length;
// // //         if (n < 2) return -1;
// // //         int[] sortedNums = nums.clone();
// // //         Arrays.sort(sortedNums);
// // //         int largest = sortedNums[n - 1];
// // //         for (int index = n - 2; index >= 0; index--) {
// // //             if (sortedNums[index] < largest)  return sortedNums[index];
// // //         }
// // //         return -1;
// // //     }
// // // }

// // // // TC- O(nlogn) = for sorting array and  SC- O(n) for storing sorted array


// // //better approach
// // class Solution {
// //     public int secondLargestElement(int[] nums) {
// //         int n = nums.length;
// //         if (n < 2) return -1;
// //         int largest = nums[0];
// //         for (int index = 1; index < n; index++) {
// //             if (nums[index] > largest) {
// //                 largest = nums[index];
// //             }
// //         }
// //         int secondLargest = 0;
// //         boolean hasSecond = false;
// //         for (int num : nums) {
// //             if (num < largest) {
// //                 if (!hasSecond || num > secondLargest) {
// //                     secondLargest = num;
// //                     hasSecond = true;
// //                 }
// //             }
// //         }
// //         if (!hasSecond) return -1;
// //         return secondLargest;
// //     }
// // }

// // TC- O(n) = for traversing array and  SC- O(1)

// class Solution {
//     public int secondLargestElement(int[] nums) {
//         int n = nums.length;
//         if (n < 2) return -1;
//         int largest = nums[0];
//         int secondLargest = 0;
//         boolean hasSecond = false;

//         for (int index = 1; index < n; index++) {
//             int current = nums[index];
//             if (current > largest) {
//                 secondLargest = largest;
//                 largest = current;
//                 hasSecond = true;
//             }
//             else if (current < largest) {
//                 if (!hasSecond || current > secondLargest) {
//                     secondLargest = current;
//                     hasSecond = true;
//                 }
//             }
//         }
//         if (!hasSecond) return -1;
//         return secondLargest;
//     }
// }

// // TC- O(n) = for traversing array and  SC- O(1)