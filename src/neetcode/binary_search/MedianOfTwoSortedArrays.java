package neetcode.binary_search;

public class MedianOfTwoSortedArrays {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        int n = (nums1 == null) ? 0 : nums1.length;
        int m = (nums2 == null) ? 0 : nums2.length;
        if (n == 0 && m == 0) return 0.0;
        if (n > m)  return findMedianSortedArrays(nums2, nums1);

        int halfLen = (m + n + 1) / 2;
        int left = 0, right = n;
        while (left <= right) {
            int i = left + (right - left) / 2;
            int j = halfLen - i;

            int aLeft = (i == 0) ? Integer.MIN_VALUE : nums1[i - 1];
            int aRight = (i == n) ? Integer.MAX_VALUE : nums1[i];
            int bLeft = (j == 0) ? Integer.MIN_VALUE : nums2[j - 1];
            int bRight = (j == m) ? Integer.MAX_VALUE : nums2[j];

            if (aLeft <= bRight && bLeft <= aRight) {
                if ((m + n) % 2 == 1) {
                    return Math.max(aLeft, bLeft);
                } else {
                    return (Math.max(aLeft, bLeft) + Math.min(bRight, aRight)) / 2.0;
                }
            } else if (aLeft > bRight) {
                right = i - 1;
            } else {
                left = i + 1;
            }
        }

        return 0.0;
    }
}
