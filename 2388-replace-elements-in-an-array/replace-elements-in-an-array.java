class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) 
    {
        Map<Integer, Integer> hash = new HashMap<>();

        for (int i = 0; i < nums.length; ++i)
        {
            hash.put(nums[i], i);
        }

        for (int[] temp: operations)
        {
            int index = hash.get(temp[0]);

            nums[index] = temp[1];
            hash.remove(temp[0]);
            hash.put(temp[1], index);
        }

        return nums;

    }
}