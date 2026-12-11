class Solution {
    public int[] productExceptSelf(int[] nums) {

        int n = nums.length;
        int[] res = new int[n];
        int PBC = 1; // productOfAllBeforeCurrent | Nothing Before First therefore 1
        int PAC = 1; // productOfAllAfterCurrent  | Nothing After Last therefore 1

        for(int i=0; i<n; i++)
        {
            res[i] = PBC;
            PBC = PBC * nums[i];
        }

        for(int i=n-1; i>=0; i--)
        {
            res[i] = res[i] * PAC;
            PAC = PAC * nums[i];
        }

        return res;
    }
}