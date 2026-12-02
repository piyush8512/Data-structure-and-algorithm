// // // public class powerset {
    
// // // }

// // import java.util.ArrayList;
// // import java.util.List;
// // class Solution {
// //     public List<List<Integer>> powerSet(int[] nums) {
// //         List<List<Integer>> result = new ArrayList<>();
// //         solve(nums, 0, new ArrayList<>(), result);
// //         return result;
// //     }

// //     private void solve(int[] nums, int index, List<Integer> current,
// //                        List<List<Integer>> result) {
// //         if (index == nums.length) {
// //             result.add(new ArrayList<>(current));
// //             return;
// //         }
// //         solve(nums, index + 1, current, result);
// //         current.add(nums[index]);
// //         solve(nums, index + 1, current, result);
// //         current.remove(current.size() - 1);
// //     }
// // }


// //tc: O(2^n) where n is the number of elements in the input array. This is because for each element, we have two choices: either include it in the current subset or exclude it. Therefore, the total number of subsets is 2^n.
// //sc: O(n) where n is the number of elements in the input array. This is because the maximum depth of the recursion tree is n, and at each level of the recursion, we store a subset of size at most n in the current list. Therefore, the space complexity is O(n).


// CALL 1 (index=0, current=[])
//   A: 0==2? No
//   B: skip 1 → start Call 2

//     CALL 2 (index=1, current=[])
//       A: 1==2? No
//       B: skip 2 → start Call 3

//         CALL 3 (index=2, current=[])
//           A: 2==2? YES → save [] → return

//       C: add 2 → current=[2]
//       D: start Call 4

//         CALL 4 (index=2, current=[2])
//           A: YES → save [2] → return

//       E: remove 2 → current=[]
//       Call 2 ends

//   C: add 1 → current=[1]
//   D: start Call 5

//     CALL 5 (index=1, current=[1])
//       A: 1==2? No
//       B: skip 2 → start Call 6

//         CALL 6 (index=2, current=[1])
//           A: YES → save [1] → return

//       C: add 2 → current=[1,2]
//       D: start Call 7

//         CALL 7 (index=2, current=[1,2])
//           A: YES → save [1,2] → return

//       E: remove 2 → current=[1]
//       Call 5 ends

//   E: remove 1 → current=[]
//   Call 1 ends