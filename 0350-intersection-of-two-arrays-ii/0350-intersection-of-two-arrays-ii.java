class Solution 
{
    public int[] intersect(int[] nums1, int[] nums2) 
    {
        HashMap<Integer, Integer> map = new HashMap<>();
        int[] arr = new int[Math.min(nums1.length, nums2.length)];
        int x = 0;

        int[] small;
        int[] large;

        if(nums1.length < nums2.length)
        {
            small = nums1;
            large = nums2;
        }
        else
        {
            small = nums2;
            large = nums1;
        }

        for(int i = 0; i < small.length; i++)
        {
            map.put(small[i], map.getOrDefault(small[i], 0) + 1);
        }

        for(int i = 0; i < large.length; i++)
        {
            if(map.containsKey(large[i]) && map.get(large[i]) > 0)
            {
                arr[x++] = large[i];
                map.put(large[i], map.get(large[i]) - 1);
            }
        }

        return Arrays.copyOf(arr, x);
    }
}