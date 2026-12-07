class Solution {
    public int maxSubArray(int[] nums) 
    {
        int sum = nums[0] ;
        int currentsum =0;
        for (int i = 0 ; i< nums.length ; i++)
        {
            currentsum += nums[i];
            sum = Math.max(currentsum,sum);
            if(currentsum < 0)
            {
                currentsum = 0;
            } 
        }    
        return sum;
    }
}