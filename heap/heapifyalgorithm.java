// public class heapifyalgorithm {
    
// }

class Solution {
    public void heapify(int[] nums, int ind, int val) {
        int oldValue = nums[ind];
        nums[ind] = val;

        if (val < oldValue) {
            heapifyUp(nums, ind);
        } else if (val > oldValue) {
            heapifyDown(nums, ind);
        }
    }

    private void heapifyUp(int[] nums, int i) {
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (nums[parent] <= nums[i]) {
                break;
            }
            swap(nums, i, parent);
            i = parent;
        }
    }

    private void heapifyDown(int[] nums, int i) {
        int n = nums.length;

        while (true) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int smallest = i;

            if (left < n && nums[left] < nums[smallest]) {
                smallest = left;
            }
            if (right < n && nums[right] < nums[smallest]) {
                smallest = right;
            }

            if (smallest == i) {
                break;
            }

            swap(nums, i, smallest);
            i = smallest;
        }
    }

    private void swap(int[] nums, int a, int b) {
        int temp = nums[a];
        nums[a] = nums[b];
        nums[b] = temp;
    }
}


public class heapifyalgorithm {
    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] nums = { 3, 5, 1, 8, 2 };
        int indexToUpdate = 2; 
        int newValue = 6; 

        System.out.println("Original array: ");
        for (int num : nums) {
            System.out.print(num + " ");
        }
        System.out.println();

        sol.heapify(nums, indexToUpdate, newValue);

        System.out.println("Array after heapify: ");
        for (int num : nums) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}

// tc: O(log n) for heapify up or down, sc: O(1) for in-place operations