// // // package Sorting.BubbleSort;

// // // public class bubblesort {
// // //     static void bubble_sort(int[] arr, int n) {
// // //         for (int i = n - 1; i >= 0; i--) {
// // //             int didSwap = 0;

// // //             for (int j = 0; j <= i - 1; j++) {
// // //                 if (arr[j] > arr[j + 1]) {
// // //                     int temp = arr[j];
// // //                     arr[j] = arr[j + 1];
// // //                     arr[j + 1] = temp;
// // //                     didSwap = 1;
// // //                 }
// // //             }
// // //             if (didSwap == 0) {
// // //                 break;
// // //             }
// // //         }

// // //         System.out.println("After bubble sort: ");
// // //         for (int i = 0; i < n; i++) {
// // //             System.out.print(arr[i] + " ");
// // //         }
// // //         System.out.println();
// // //     }

// // //     public static void main(String args[]) {
// // //         // int arr[] = { 13, 46, 24, 52, 20, 9 };
// // //         int arr[] = { 9, 13, 20, 24, 46, 52 };
// // //         int n = arr.length;
// // //         System.out.println("Before Using Bubble Sort: ");
// // //         for (int i = 0; i < n; i++) {
// // //             System.out.print(arr[i] + " ");
// // //         }
// // //         System.out.println();
// // //         bubble_sort(arr, n);
// // //     }

// // // }

// // //bruteforce
// // class Solution {
// //     public int[] bubbleSort(int[] arr) {
// //         int n = arr.length;
// //         for (int pass = 0; pass < n - 1; pass++) {
// //             for (int current = 0; current < n - pass - 1; current++) {
// //                 if (arr[current] > arr[current + 1]) {
// //                     int temporary = arr[current];
// //                     arr[current] = arr[current + 1];
// //                     arr[current + 1] = temporary;
// //                 }
// //             }
// //         }
// //         return arr;
// //     }
// // }

// // //tc: O(n^2)
// // //sc: O(1)


// // //optmial solution
// // class Solution {
// //     public int[] bubbleSort(int[] arr) {
// //         int n = arr.length;
// //         for (int pass = 0; pass < n - 1; pass++) {
// //             boolean swapped = false;
// //             for (int current = 0; current < n - pass - 1; current++) {
// //                 if (arr[current] > arr[current + 1]) {
// //                     int temporary = arr[current];
// //                     arr[current] = arr[current + 1];
// //                     arr[current + 1] = temporary;
// //                     swapped = true;
// //                 }
// //             }
// //             if (!swapped) {
// //                 break;
// //             }
// //         }
// //         return arr;
// //     }
// // }
// // //tc: O(n^2) in worst case, O(n) in best case
// // //sc: O(1)



// //reucursion solution
// class Solution {
//     public int[] bubbleSort(int[] nums) {
//         sort(nums, nums.length);
//         return nums;
//     }

//     // Replaces the outer loop
//     private void sort(int[] nums, int n) {
//         if (n <= 1) {
//             return;
//         }

//         boolean swapped = bubble(nums, 0, n);

//         if (!swapped) {
//             return; // already sorted
//         }

//         sort(nums, n - 1);
//     }

//     private boolean bubble(int[] nums, int current, int n) {
//         if (current >= n - 1) {
//             return false;
//         }

//         boolean swapped = false;

//         if (nums[current] > nums[current + 1]) {
//             int temporary = nums[current];
//             nums[current] = nums[current + 1];
//             nums[current + 1] = temporary;
//             swapped = true;
//         }

//         boolean laterSwapped = bubble(nums, current + 1, n);

//         return swapped || laterSwapped;
//     }
// }

//tc : O(n^2) in worst case, O(n) in best case
//oc : O(n) due to recursion stack