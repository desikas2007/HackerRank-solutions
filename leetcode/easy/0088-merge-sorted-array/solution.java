class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int[] all = new int[m + n];

        // copy real values of nums1
        for (int i = 0; i < m; i++) {
            all[i] = nums1[i];
        }
        // copy nums2
        for (int i = 0; i < n; i++) {
            all[m + i] = nums2[i];
        }

        java.util.Arrays.sort(all);   // sort small to large

        // write back into nums1
        for (int i = 0; i < all.length; i++) {
            nums1[i] = all[i];
        }
    }
}