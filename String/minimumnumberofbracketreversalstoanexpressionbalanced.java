// // public class minimumnumberofbracketreversalstoanexpressionbalanced {
    
// // }


// class Solution {
//     public int countRev(String s) {
//         if (s.length() % 2 != 0) return -1;
//         int open = 0, close = 0; 

//         for (int i = 0; i < s.length(); i++) {
//             if (s.charAt(i) == '(') {
//                 open++;
//             } else if (open > 0) {
//                 open--;
//             } else {
//                 close++;
//             }
//         }

//         return (open + 1) / 2 + (close + 1) / 2;
//     }
// }

//ouptut
// Input: s = ")(())((("
// Output: 3