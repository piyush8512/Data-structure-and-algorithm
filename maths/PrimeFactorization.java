// // // // // package maths;

// // // // // // public class primefactorisationtilln {
    
// // // // // // }

// // // // // import java.util.*;

// // // // // public class primefactorisationtilln {

// // // // //     static boolean isPrime(int num) {
// // // // //         if (num < 2) return false;
// // // // //         for (int i = 2; i * i <= num; i++) {
// // // // //             if (num % i == 0) {
// // // // //                 return false;
// // // // //             }
// // // // //         }
// // // // //         return true;
// // // // //     }
// // // // //     static List<Integer> primeFactors(int n) {
// // // // //         List<Integer> list = new ArrayList<>();

// // // // //         for (int i = 2; i <= n; i++) {
// // // // //             if (n % i == 0) {
// // // // //                 if (isPrime(i)) {
// // // // //                     list.add(i);
// // // // //                 }
// // // // //             }
// // // // //         }
// // // // //         return list;
// // // // //     }

// // // // //     public static void main(String[] args) {
// // // // //         int n = 36;
// // // // //         List<Integer> result = primeFactors(n);
// // // // //         System.out.println(result);
// // // // //     }
// // // // // }
// // // // output: [2, 3]

// // // // //tc O(n) × O(√n)
// // // // //sc  O(n)


// // // // //soltuion 2
// // // // import java.util.*;

// // // // public class PrimeFactorization {

// // // //     static List<Integer> primeFactors(int n) {
// // // //         List<Integer> list = new ArrayList<>();
// // // //         for (int i = 2; i * i <= n; i++) {
// // // //             if (n % i == 0) {
// // // //                 while (n % i == 0) {
// // // //                     list.add(i);
// // // //                     n = n / i;
// // // //                 }
// // // //             }
// // // //         }
// // // //         if (n != 1) {
// // // //             list.add(n);
// // // //         }
// // // //         return list;
// // // //     }

// // // //     public static void main(String[] args) {
// // // //         int n = 780;

// // // //         List<Integer> result = primeFactors(n);

// // // //         System.out.println(result);
// // // //     }
// // // // }

// // // // //tc O(√n)
// // // // //sc O(1)


// // // // //soltuion 3

// // // // Example 1:
// // // // Input : queries = [2, 3, 4, 5, 6]
// // // // Output : [ [2], [3], [2, 2], [5], [2, 3] ]
// // // // Explanation : The values 2, 3, 5 are itself prime numbers.
// // // // The prime factorization of 4 will be --> 2 * 2.
// // // // The prime factorization of 6 will be --> 2 * 3.


// // // import java.util.*;

// // // class Solution {

// // //     public List<List<Integer>> primeFactors(int[] queries) {
// // //         List<List<Integer>> result = new ArrayList<>();
// // //         for (int num : queries) {
// // //             List<Integer> factors = new ArrayList<>();
// // //             for (int i = 2; i * i <= num; i++) {
// // //                 while (num % i == 0) {
// // //                     factors.add(i);
// // //                     num = num / i;
// // //                 }
// // //             }
// // //             if (num > 1) {
// // //                 factors.add(num);
// // //             }
// // //             result.add(factors);
// // //         }
// // //         return result;
// // //     }
// // // }

// // // public class PrimeFactorization {
// // //     public static void main(String[] args) {
// // //         Solution solution = new Solution();
// // //         int[] queries = {2, 3, 4, 5, 6};
// // //         List<List<Integer>> result = solution.primeFactors(queries);
// // //         System.out.println(result);
// // //     }
// // // }
// // // //tc O(√n) for each query
// // // //sc O(1) for each query











// // import java.util.*;

// // class Solution {
// //     public List<Integer> primeTillN(int n) {
// //         if (n < 2) return new ArrayList<>();
// //         boolean[] isPrime = new boolean[n + 1];
// //         Arrays.fill(isPrime, true);
// //         isPrime[0] = false;
// //         isPrime[1] = false;
// //         List<Integer> primes = new ArrayList<>();
// //         for (long p = 2; p <= n; ++p) {
// //             if (!isPrime[(int) p]) continue;
// //             primes.add((int) p);
// //             for (long multiple = p * p;
// //                  multiple <= n;
// //                  multiple += p) {
// //                 isPrime[(int) multiple] = false;
// //             }
// //         }
// //         return primes;
// //     }
// // }

// // public class PrimeFactorization {
// //     public static void main(String[] args) {
// //         Solution solution = new Solution();
// //         int n = 7;
// //         List<Integer> primes = solution.primeTillN(n);
// //         for (int prime : primes) {
// //             System.out.print(prime + " ");
// //         }
// //         System.out.println();
// //     }
// // }
// // //outpuyt: 2 3 5 7
// // //tc O(n log log n)
// // //sc O(n)





// //optmial solution of finging all prime numbers till n using sieve of eratosthenes
// import java.util.*;

// class Solution {
//     private int[] buildSmallestPrimeFactors(int limit) {.
//         int[] spf = new int[limit + 1];
//         for (long p = 2; p <= limit; ++p) {
//             if (spf[(int) p] != 0) {
//                 continue;
//             }
//             spf[(int) p] = (int) p;
//             for (long multiple = p * p;
//                  multiple <= limit;
//                  multiple += p) {
//                 if (spf[(int) multiple] == 0) {
//                     spf[(int) multiple] = (int) p;
//                 }
//             }
//         }
//         return spf;
//     }
//     public List<List<Integer>> primeFactors(List<Integer> queries) {
//         if (queries.isEmpty())  return new ArrayList<>();
//         int limit = Collections.max(queries);
//         List<List<Integer>> result = new ArrayList<>();

//         for (int i = 0; i < queries.size(); ++i) {
//             result.add(new ArrayList<>());
//         }
//         if (limit < 2) {
//             return result;
//         }
//         int[] spf = buildSmallestPrimeFactors(limit);
//         for (int i = 0; i < queries.size(); ++i) {
//             int number = queries.get(i);
//             while (number > 1) {
//                 int factor = spf[number];
//                 result.get(i).add(factor);
//                 number /= factor;
//             }
//         }

//         return result;
//     }
// }

// public class PrimeFactorization {
//     public static void main(String[] args) {
//         List<Integer> queries = Arrays.asList(7, 12, 18);
//         Solution solution = new Solution();
//         List<List<Integer>> result = solution.primeFactors(queries);

//         for (int i = 0; i < queries.size(); ++i) {
//             System.out.print(queries.get(i) + ":");

//             for (int factor : result.get(i)) {
//                 System.out.print(" " + factor);
//             }

//             System.out.println();
//         }
//     }
// }



import java.util.*;

class Solution {

    public List<List<Integer>> primeFactors(int[] queries) {

        // Handle empty input.
        if (queries.length == 0) {
            return new ArrayList<>();
        }

        // Find maximum number in queries.
        int limit = 0;

        for (int i = 0; i < queries.length; i++) {
            limit = Math.max(limit, queries[i]);
        }

        // Create result list.
        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < queries.length; i++) {
            result.add(new ArrayList<>());
        }

        // Numbers smaller than 2 have no prime factors.
        if (limit < 2) {
            return result;
        }

        // Build SPF array once.
        int[] spf = buildSmallestPrimeFactors(limit);

        // Find prime factors of every query.
        for (int i = 0; i < queries.length; i++) {

            int num = queries[i];

            while (num > 1) {

                // Get smallest prime factor.
                int factor = spf[num];

                // Store the prime factor.
                result.get(i).add(factor);

                // Divide by that factor.
                num = num / factor;
            }
        }

        return result;
    }

    private int[] buildSmallestPrimeFactors(int limit) {

        int[] spf = new int[limit + 1];

        for (int p = 2; p <= limit; p++) {

            if (spf[p] != 0) {
                continue;
            }

            // A prime number is its own SPF.
            spf[p] = p;

            // Mark multiples of p.
            for (long multiple = (long) p * p;
                 multiple <= limit;
                 multiple += p) {

                if (spf[(int) multiple] == 0) {
                    spf[(int) multiple] = p;
                }
            }
        }

        return spf;
    }
}
