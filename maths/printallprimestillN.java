// public class printallprimestillN {
    
// }

import java.util.*;
class Solution {
    public ArrayList<Integer> primeTillN(int n) {
        boolean[] isPrime = new boolean[n + 1];
        Arrays.fill(isPrime, true);
        isPrime[0] = false;
        isPrime[1] = false;
        for (int i = 2; i * i <= n; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j <= n; j += i) {
                    isPrime[j] = false;
                }
            }
        }
        ArrayList<Integer> ans = new ArrayList<>();
        for (int i = 2; i <= n; i++) {
            if (isPrime[i]) {
                ans.add(i);
            }
        }
        return ans;   
    }
}
//tc: O(n log log n) using Sieve of Eratosthenes
//sc: O(n) for the isPrime array and O(k) for the ans array where k is the number of primes found