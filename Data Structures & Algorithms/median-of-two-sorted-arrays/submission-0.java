class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        
        int n1 = nums1.length;
        int n2 = nums2.length;

        int[] nums3 = new int[n1+n2];

        int n3 = nums3.length;

        int k = 0;

        for(int i = 0; i < nums1.length; i++)
        {
            nums3[k++] = nums1[i];
        }

        for(int i = 0; i < nums2.length; i++)
        {
            nums3[k++] = nums2[i];
        }

        Arrays.sort(nums3);

        if(n3 % 2 != 0)
        {
            return (double)nums3[n3/2];
        }
        else
        {
            return (double)(nums3[n3/2] + nums3[n3/2 - 1]) / 2;
        }
    }
}
