// // package String;

// // public class reverseeverywordinastring {
    
// // }

// import java.util.*;
// class Solution {
//     public String reverseEveryWord(String s) {
//         Stack<Character> stack = new Stack<>();
//         StringBuilder result = new StringBuilder();
//         for (int i = 0; i < s.length(); i++) {
//             if (s.charAt(i) != ' ') {
//                 stack.push(s.charAt(i));
//             } else {
//                 while (!stack.isEmpty()) {
//                     result.append(stack.pop());
//                 }
//                 result.append(s.charAt(i));
//             }
//         }
//         while (!stack.isEmpty()) {
//             result.append(stack.pop());
//         }
//         return result.toString();
//     }
// }

// class Main {
//     public static void main(String[] args) {
//         String s = "  DSA   is fun ";
//         Solution sol = new Solution();
//         System.out.println(sol.reverseEveryWord(s));
//     }
// }

// //tc: O(n) where n is the length of the input string, as we traverse it once to extract words and once to join them.
// //sc: O(n) in the worst case, if the input string consists of only one



//optmial solution


class Solution {
    /*
       Reverses characters between left and right index
       inside the same character array.
    */
    private void reverseRange(char[] chars, int left, int right) {
        while (left < right) {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;

            left++;
            right--;
        }
    }

    /*
       Reverses every word in the string while keeping
       word order and spaces unchanged.
    */
    public String reverseEveryWord(String s) {
        char[] chars = s.toCharArray();
        int n = chars.length;
        int i = 0;

        while (i < n) {
            /*
               Spaces are skipped because they must remain
               at the same positions in the final string.
            */
            if (chars[i] == ' ') {
                i++;
            } else {
                /*
                   This marks the first character of the
                   current word.
                */
                int start = i;

                while (i < n && chars[i] != ' ') {
                    i++;
                }

                /*
                   i is now one step after the word, so the
                   last character is present at i - 1.
                */
                int end = i - 1;

                reverseRange(chars, start, end);
            }
        }

        return new String(chars);
    }
}

class Main {
    public static void main(String[] args) {
        // Driver code starts
        String s = "  DSA   is fun ";

        Solution sol = new Solution();
        System.out.println(sol.reverseEveryWord(s));
    }
}

//tc: O(n) where n is the length of the input string, as we traverse it once to extract words and once to join them.
//sc: O(n) in the worst case, if the input string consists of only one