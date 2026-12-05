// //* prime numbr | infosys


    
// // }


// //bruteforcesolution 

// class Solution {
//     private boolean isValidDigit(long index, long digit) {
//         if (index % 2 == 0) {
//             return digit == 0 || digit == 2 || digit == 4 ||
//                    digit == 6 || digit == 8;
//         }
//         return digit == 2 || digit == 3 || digit == 5 || digit == 7;
//     }

//     private long generateStrings(long index, long n) {
//         if (index == n) return 1;
//         long totalWays = 0;
//         for (int digit = 0; digit <= 9; digit++) {
//             if (isValidDigit(index, digit)) {
//                 totalWays += generateStrings(index + 1, n);
//             }
//         }
//         return totalWays;
//     }

//     public long countGoodNumbers(long n) {
//         return generateStrings(0, n);
//     }
// }

//tc: O(5^(n/2) * 4^(n/2)) in the worst case, where n is the length of the string. This is because for even indices, we have 5 choices (0, 2, 4, 6, 8) and for odd indices, we have 4 choices (2, 3, 5, 7). The recursion explores all combinations of these choices.



// public class CountGoodnumbers {
//     static final int MOD = 1_000_000_007;
    
//     // Recursive function to count good numbers
//     public static int countGoodNumbers(int index, int n) {
//         if (index == n) {  
//             return 1;
//         }
//         int result = 0;
//         if (index % 2 == 0) {  
//             int[] evenDigits = {0, 2, 4, 6, 8};
//             for (int digit : evenDigits) {
//                 result = (result + countGoodNumbers(index + 1, n)) % MOD;
//             }
//         } 
//         else {  
//             int[] primeDigits = {2, 3, 5, 7};
//             for (int digit : primeDigits) {
//                 result = (result + countGoodNumbers(index + 1, n)) % MOD;
//             }
//         }
//         return result;
//     }

//     public static void main(String[] args) {
//         java.util.Scanner sc = new java.util.Scanner(System.in);
//         int n = 1;
//         System.out.println(countGoodNumbers(0, n));
//     }
// }
