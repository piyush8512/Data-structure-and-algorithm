// // public class longestPalindromicSubstring {
    
// // }


// class Solution {
//     private int[] expandAroundCenter(String s, int left, int right) {
//         int n = s.length();
//         while (left >= 0 && right < n && s.charAt(left) == s.charAt(right)) {
//             left--;
//             right++;
//         }
//         return new int[]{left + 1, right - left - 1};
//     }

//     public String longestPalindrome(String s) {
//         int bestStart = 0;
//         int bestLength = 0;
//         for (int i = 0; i < s.length(); i++) {
//             int[] odd = expandAroundCenter(s, i, i);
//             int[] even = expandAroundCenter(s, i, i + 1);
//             int[] candidate = odd[1] >= even[1] ? odd : even;
//             if (candidate[1] > bestLength) {
//                 bestStart = candidate[0];
//                 bestLength = candidate[1];
//             }
//         }
//         return s.substring(bestStart, bestStart + bestLength);
//     }
// }

//tc: O(n^2)
//sc: O(1)