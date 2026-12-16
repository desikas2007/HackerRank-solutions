class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
       int [] all = new int[m+n];
       for(int i =0;i<m;i++){
        all[i] = nums1[i];
      }
      for(int i = 0;i < n; i++){
        all[m+i] = nums2[i];
      }
      java.util.Arrays.sort(all);
      for(int i = 0 ;i < all.length ; i++){
           nums1[i] = all[i];
      }

    }
}