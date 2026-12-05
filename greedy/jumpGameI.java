// public class jumpGameI {
    
// }

class Solution {
    private boolean canReachFrom(int index, int[] nums, int[] memo) {
        if (index >= nums.length - 1) return true;
        if (memo[index] != -1) return memo[index] == 1;
        int farthest = Math.min(nums.length - 1, index + nums[index]);
        for (int next = index + 1; next <= farthest; next++) {
            if (canReachFrom(next, nums, memo)) {
                memo[index] = 1;
                return true;
            }
        }
        memo[index] = 0;
        return false;
    }
    public boolean canJump(int[] nums) {
        int[] memo = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            memo[i] = -1;
        }
        return canReachFrom(0, nums, memo);
    }
}