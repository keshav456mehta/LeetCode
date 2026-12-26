
class Solution 
{
    public List<Integer> findDisappearedNumbers(int[] nums) 
    {
        List<Integer> ans = new ArrayList<>();
        boolean[] visited = new boolean[nums.length + 1];

        // Step 1: Mark present numbers
        for(int i = 0; i < nums.length; i++)
        {
            visited[nums[i]] = true;
        }

        // Step 2: Find missing numbers
        for(int i = 1; i <= nums.length; i++)
        {
            if(!visited[i])
            {
                ans.add(i);
            }
        }

        return ans;
    }
}
