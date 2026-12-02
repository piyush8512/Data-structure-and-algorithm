class Solution {
    public int linearSearch(int nums[], int target) {
        int n = nums.length;
        for(int i=0; i<n; i++){
            if(nums[i]== target) return i;
        }
        return -1;
    }
}


public class linearserach {
    public static void main(String[] args) {
        int nums[] = { 1, 2, 3, 4, 5 };
        int target = 3;
        Solution solution = new Solution();
        int ans = solution.linearSearch(nums, target);
        if(ans != -1){
            System.out.println("Element found at index: " + ans);
        } else {
            System.out.println("Element not found in the array.");
        }
    }
}
///tc 0(n)
/// sc 0(1)