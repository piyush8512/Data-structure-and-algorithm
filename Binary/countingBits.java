package Binary;

import java.util.Arrays;
class Solution {
    public int[] countBits(int n) {
        int[] ans = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            ans[i] = ans[i >> 1] + (i & 1);
        }
        return ans;
    }
}

public class countingBits {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int n = 5;
        int[] result = solution.countBits(n);
        System.out.println(Arrays.toString(result)); // Output: [0, 1, 1, 2, 1, 2]
    }
}

//tc O(n) where n is the input number
// sc O(n) since we are using an array of size n + 1 to store