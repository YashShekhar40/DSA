class Solution {
    public boolean containsDuplicate(int[] nums) 
    {
        HashMap<Integer, Integer> freq = new HashMap<>();

        for (int num: nums)
        {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        for (int key : freq.keySet())
        {
            if (freq.get(key) >= 2)
            {
                return true;
            }
        }

        return false;
        
    }
}