package neetcode.binary_search;

public class FindMinimumInRotatedSortedArray {
    public int findMin(int[] nums) {
        if (nums == null || nums.length == 0) return 0;

        int min = nums[0];
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] >= nums[left]) {
                min = Math.min(min, nums[left]);
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return min;
    }
}
