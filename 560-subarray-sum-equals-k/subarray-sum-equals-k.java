class Solution {
    public int subarraySum(int[] nums, int k) 
    {
        int start = 0;
        int end = 0;
        int ret = 0;

        int n = nums.length;

        while (start < n)
        {
            int sum = 0;
            end = start;
            while (end < n)
            {
                sum += nums[end];
                if (sum == k)
                {
                    ++ret;
                }
                ++end;
            }

            ++start;
        }

        return ret;
        
    }
}