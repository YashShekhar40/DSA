class Solution {
    public boolean canAliceWin(int n) 
    {
        int curr = n;
        int temp = 0;

        while (10 - temp <= curr)
        {
            curr -= (10 - temp);
            ++temp;
        }

        return (temp % 2 == 1);
    }
}