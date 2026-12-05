// public class buildheapfromagivenArray {
    
// }
class Solution {
    public void buildMinHeap(int[] nums) {
        int n = nums.length;
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(nums, n, i);
        }
    }

    private void heapify(int[] nums, int n, int i) {
        while (true) {
            int smallest = i;
            int left = 2 * i + 1;
            int right = 2 * i + 2;

            if (left < n && nums[left] < nums[smallest]) smallest = left;
            if (right < n && nums[right] < nums[smallest]) smallest = right;

            if (smallest == i) break;

            int temp = nums[i];
            nums[i] = nums[smallest];
            nums[smallest] = temp;

            i = smallest;
        }
    }
}class Solution {
    public void buildMinHeap(int[] nums) {
        int n = nums.length;
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(nums, n, i);
        }
    }

    private void heapify(int[] nums, int n, int i) {
        while (true) {
            int smallest = i;
            int left = 2 * i + 1;
            int right = 2 * i + 2;

            if (left < n && nums[left] < nums[smallest]) smallest = left;
            if (right < n && nums[right] < nums[smallest]) smallest = right;

            if (smallest == i) break;

            int temp = nums[i];
            nums[i] = nums[smallest];
            nums[smallest] = temp;

            i = smallest;
        }
    }
}

//tc: O(n) for building the heap, where n is the number of elements in the array.
//sc: O(1) for in-place heap construction, as no additional data structures are used.