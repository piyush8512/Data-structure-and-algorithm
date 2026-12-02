// // // // public class countprimesinrangeLtoR {

// // // // }

// // // class Solution {
// // //     private boolean isPrime(long number) {
// // //         if (number < 2)
// // //             return false;
// // //         for (long divisor = 2; divisor <= number / divisor; divisor++) {
// // //             if (number % divisor == 0)
// // //                 return false;
// // //         }
// // //         return true;
// // //     }

// // //     public ArrayList<Integer> primesInRange(ArrayList<int[]> queries) {
// // //         ArrayList<Integer> result = new ArrayList<>();
// // //         for (int[] q : queries) {
// // //             int left = q[0];
// // //             int right = q[1];
// // //             int count = 0;

// // //             for (long number = Math.max(2, left); number <= right; number++) {
// // //                 if (isPrime(number))
// // //                     count++;
// // //             }
// // //             result.add(count);
// // //         }
// // //         return result;
// // //     }
// // // }

// // // // tc: o(n * sqrt(m)) where n is the number of queries and m is the average range size, sc: o(1)


// // class Solution {
// //     // Check whether the number is prime using trial division.
// //     private boolean isPrime(long number) {
// //         if (number < 2) {
// //             return false;
// //         }

// //         // Check up to the square root. Division avoids multiplication overflow.
// //         for (long divisor = 2; divisor <= number / divisor; divisor++) {
// //             if (number % divisor == 0) {
// //                 return false;
// //             }
// //         }

// //         return true;
// //     }

// //     // Return one prime count for each inclusive range, in query order.
// //     public int[] primesInRange(int[][] queries) {
// //         int[] result = new int[queries.length];

// //         for (int i = 0; i < queries.length; i++) {
// //             int left = queries[i][0];
// //             int right = queries[i][1];
// //             int count = 0;

// //             // Skip values below 2. A long counter can step past Integer.MAX_VALUE.
// //             for (long number = Math.max(2, left); number <= right; number++) {
// //                 if (isPrime(number)) {
// //                     count++;
// //                 }
// //             }

// //             result[i] = count;
// //         }

// //         return result;
// //     }
// // }

// // public class Main {
// //     public static void main(String[] args) {
// //         Solution solution = new Solution();
// //         int[][] queries = {{2, 5}, {4, 7}};

// //         // Print one count per line.
// //         for (int count : solution.primesInRange(queries)) {
// //             System.out.println(count);
// //         }
// //     }
// // }

// class Solution {
//     public ArrayList<Integer> primesInRange(ArrayList<int[]> queries) {
//         int limit = 0;
//         for (int[] query : queries) {
//             limit = Math.max(limit, query[1]);
//         }
//         ArrayList<Integer> result = new ArrayList<>();
//         if (limit < 2) {
//             for (int i = 0; i < queries.size(); i++) {
//                 result.add(0);
//             }
//             return result;
//         }

//         boolean[] isPrime = new boolean[limit + 1];
//         Arrays.fill(isPrime, true);
//         isPrime[0] = false;
//         isPrime[1] = false;

//         for (int p = 2; p <= limit / p; p++) {
//             if (!isPrime[p]) continue;
//             for (long multiple = 1L * p * p; multiple <= limit; multiple += p) {
//                 isPrime[(int) multiple] = false;
//             }
//         }

//         int[] primeCount = new int[limit + 1];
//         for (int number = 2; number <= limit; number++) {
//             primeCount[number] = primeCount[number - 1] + (isPrime[number] ? 1 : 0);
//         }

//         for (int[] query : queries) {
//             int left = query[0];
//             int right = query[1];

//             if (right < 2) {
//                 result.add(0);
//                 continue;
//             }

//             int beforeLeft = left > 1 ? primeCount[left - 1] : 0;
//             result.add(primeCount[right] - beforeLeft);
//         }

//         return result;
//     }
// }


// // tc: o(n * log(log(m)) + m) where n is the number of queries and m is the maximum range size, sc: o(m)
