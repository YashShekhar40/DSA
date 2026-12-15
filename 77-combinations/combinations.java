class Solution {
    public List<List<Integer>> combine(int n, int k) 
    {
        //k numbers && [1, n] is range

        Set<List<Integer>> set = new HashSet<>();

        func(set, new ArrayList<>(), k, n, 1, 1);

        // System.out.println(set);

        List<List<Integer>> ret = new ArrayList<>(set);
        return ret;
    }

    void func (Set<List<Integer>> ret, List<Integer> curr, int k, int n, int count, int num)
    {
        if (count > k)
        {
            ret.add(new ArrayList<>(curr));
            return;
        }

        if (num > n)
        {
            return;
        }

        //take
        curr.add(num);
        // System.out.println(curr + "   " + count);
        func (ret, curr, k, n, count + 1, num + 1);

        //not take
        curr.remove(count - 1);
        func (ret, curr, k, n , count, num + 1);

        
    }
}