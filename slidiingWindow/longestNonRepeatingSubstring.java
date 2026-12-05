// // // // // // // package slidiingWindow;

// // // // // // // public class lengthofLongestSubstringwithoutanyRepeatingCharacter {
    
// // // // // // // }

// // // // // // import java.util.*;

// // // // // // class Solution {
// // // // // //     public int longestNonRepeatingSubstring(String s) {
// // // // // //         int n = s.length();
// // // // // //         int maxLen = 0;
// // // // // //         for (int i = 0; i < n; i++) {
// // // // // //             int[] hash = new int[256]; 
// // // // // //             Arrays.fill(hash, 0);

// // // // // //             for (int j = i; j < n; j++) {
// // // // // //                 if (hash[s.charAt(j)] == 1) break; // Found a repeat
// // // // // //                 hash[s.charAt(j)] = 1;

// // // // // //                 int len = j - i + 1;
// // // // // //                 maxLen = Math.max(maxLen, len);
// // // // // //             }
// // // // // //         }
// // // // // //         return maxLen;
// // // // // //     }
// // // // // // }

// // // // // // // Separate main class
// // // // // // public class lengthofLongestSubstringwithoutanyRepeatingCharacter {
// // // // // //     public static void main(String[] args) {
// // // // // //         String input = "cadbzabcd";

// // // // // //         Solution sol = new Solution();
// // // // // //         int length = sol.longestNonRepeatingSubstring(input);

// // // // // //         System.out.println("Length of longest substring without repeating characters: " + length);
// // // // // //     }
// // // // // // }

// // // // // // // Time Complexity: O(n^2)
// // // // // // // Space Complexity: O(1)


// // // // // // Optimized Solution using Sliding Window

// // // // // import java.util.*;

// // // // // class Solution {
// // // // //     public int longestNonRepeatingSubstring(String s) {
// // // // //         int n = s.length();
// // // // //         int HashLen = 256;
// // // // //         int[] hash = new int[HashLen];
// // // // //         Arrays.fill(hash, -1);

// // // // //         int l = 0, r = 0, maxLen = 0;
// // // // //         while (r < n) {
// // // // //             if (hash[s.charAt(r)] >= l) {
// // // // //                 l = Math.max(hash[s.charAt(r)] + 1, l);
// // // // //             }
// // // // //             int len = r - l + 1;
// // // // //             maxLen = Math.max(len, maxLen);
// // // // //             hash[s.charAt(r)] = r;
// // // // //             r++;
// // // // //         }
// // // // //         return maxLen;
// // // // //     }
// // // // // }

// // // // // // Separate main class
// // // // // public class lengthofLongestSubstringwithoutanyRepeatingCharacter {
// // // // //     public static void main(String[] args) {
// // // // //         String s = "cadbzabcd";
// // // // //         Solution sol = new Solution();
// // // // //         int result = sol.longestNonRepeatingSubstring(s);
// // // // //         System.out.println("The maximum length is:");
// // // // //         System.out.println(result);
// // // // //     }
// // // // // }


// // // // // // Time Complexity: O(n)
// // // // // // Space Complexity: O(1)


// // // // //burtforce solution
// // // // class Solution {
// // // //     private boolean hasUniqueCharacters(
// // // //         String s,
// // // //         int start,
// // // //         int end
// // // //     ) {
// // // //         Set<Character> seen = new HashSet<>();
// // // //         for (int i = start; i <= end; i++) {
// // // //             if (seen.contains(s.charAt(i))) return false;
// // // //             seen.add(s.charAt(i));
// // // //         } return true;
// // // //     }
// // // //     public int longestNonRepeatingSubstring(String s) {
// // // //         int n = s.length(), maxLen = 0;
// // // //         for (int start = 0; start < n; start++) {
// // // //             for (int end = start; end < n; end++) {
// // // //                 if (!hasUniqueCharacters(s, start, end)) break;
// // // //                 maxLen = Math.max(
// // // //                     maxLen,
// // // //                     end - start + 1
// // // //                 );
// // // //             }
// // // //         }  return maxLen;
// // // //     }
// // // // }

// // // //tc: O(n^3) where n is the length of the string
// // // //sc: O(n) where n is the length of the string


// // // //better solution using twoloops
// // // class Solution {
// // //     public int longestNonRepeatingSubstring(String s) {
// // //         int n = s.length(), maxLen = 0;
// // //         for (int start = 0; start < n; start++) {
// // //             Set<Character> seen = new HashSet<>();
// // //             for (int end = start; end < n; end++) {
// // //                 if (seen.contains(s.charAt(end))) break;
// // //                 seen.add(s.charAt(end));
// // //                 maxLen = Math.max(
// // //                     maxLen,
// // //                     end - start + 1
// // //                 );
// // //             }
// // //         } return maxLen;
// // //     }
// // // }
// // // //tc: O(n^2) where n is the length of the string
// // // //sc: O(n) where n is the length of the string




// // import java.util.*;

// // class Solution {
// //     public int lengthOfLongestSubstring(String s) {
// //         Map<Character, Integer> lastSeen = new HashMap<>();
// //         int left = 0;
// //         int maxLen = 0;
// //         for (int right = 0; right < s.length(); right++) {
// //             char current = s.charAt(right);
// //             if (
// //                 lastSeen.containsKey(current) &&
// //                 lastSeen.get(current) >= left
// //             ) {
// //                 left = lastSeen.get(current) + 1;
// //             }
// //             lastSeen.put(current, right);
// //             maxLen = Math.max(
// //                 maxLen,
// //                 right - left + 1
// //             );
// //         }
// //         return maxLen;
// //     }
// // }

// // //tc: O(n) where n is the length of the string
// // //sc: O(n) where n is the length of the string

// class Solution {

//     // Uses a fixed array for
//     // lowercase English characters.
//     public int lengthOfLongestSubstring(String s) {
//         int[] present = new int[26];

//         int left = 0;
//         int maxLen = 0;

//         // Expand the window with right.
//         for (int right = 0; right < s.length(); right++) {
//             int currentIndex =
//                 s.charAt(right) - 'a';

//             // Remove characters until
//             // the duplicate leaves the window.
//             while (present[currentIndex] == 1) {
//                 int leftIndex =
//                     s.charAt(left) - 'a';

//                 present[leftIndex] = 0;
//                 left++;
//             }

//             present[currentIndex] = 1;

//             maxLen = Math.max(
//                 maxLen,
//                 right - left + 1
//             );
//         }

//         return maxLen;
//     }
// }

