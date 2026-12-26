
class Solution 
{
    public List<Integer> findDisappearedNumbers(int[] nums) 
    {
        HashMap<Integer,Integer> map = new HashMap<>();
        List<Integer> ans = new ArrayList<>();

        for(int i = 0; i < nums.length; i++)
        {
            map.put(nums[i], i);
        }

        for(int n = 1; n <= nums.length; n++)
        {
            if(!map.containsKey(n))
            {
                ans.add(n);
            }
        }

        return ans;
    }
}
