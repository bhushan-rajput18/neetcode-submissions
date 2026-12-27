class Solution {
    public int minEatingSpeed(int[] piles, int h) {


        // finding maximum to set range
        int max = 0;
        for(int pile : piles)
        {
            max = Math.max(max, pile);
        }

        // apply binary search on range 
        
        int start = 1;
        int end = max;

        while(start <= end )
        {
            int mid = start + (end - start ) / 2;

            //To calculate how much hrs mid taking to complete pile 
            long hours = 0; // at one test case hour was to big 
            for(int pile : piles)
            {
                hours = hours + (pile + mid - 1) / mid;
            }

            // Now compare the hours with hours limit h
            if(hours <= h)
            {
                end = mid - 1;
            }
            else 
            {
                start = mid + 1;
            }

        }
        return start;
    }
}