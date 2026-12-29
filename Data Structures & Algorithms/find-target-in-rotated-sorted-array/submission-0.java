class Solution {
    public int search(int[] nums, int target) {
        
        int n = nums.length;
        int start = 0;
        int end = n - 1;


        // Step - 1 : find minimum 
        while(start < end)
        {
            int mid = start + ( end - start ) / 2;

            if(nums[mid] > nums[end])
            {
                start = mid + 1;
            }
            else
            {
                end = mid;
            }
        }


        int pivot = start;

        // Step 2: Identify the correct sorted half
        if(target >= nums[pivot] && target <= nums[n - 1])
        {
            return binarySearch(nums, pivot, n - 1, target);
        }
        else
        {
            return binarySearch(nums, 0, pivot - 1, target);
        }

    }

        // Normal Binary Search 
        public int binarySearch(int[] nums, int start, int end, int target)
        {

            while(start <= end)
            {
                int mid = start + ( end - start ) / 2;

                if(nums[mid] == target)
                {
                    return mid;
                }
                else if(nums[mid] < target)
                {
                    start = mid + 1;
                }
                else
                {
                    end = mid - 1;
                }
            }

            return -1;
       }

}
