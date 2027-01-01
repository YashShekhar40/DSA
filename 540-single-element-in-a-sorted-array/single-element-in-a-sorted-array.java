//check the diff between the mid and the side where the total count is odd!
class Solution {
    public int singleNonDuplicate(int[] nums) 
    {
        int left = 0;
        int right = nums.length - 1;

        int mid = (left + right) / 2;

        while (left <= right)
        {
            int mid_num = nums[mid];

            if (mid + 1 < nums.length && mid_num == nums[mid + 1])
            {
                
            }

            else if (mid - 1 >= 0 && mid_num == nums[mid - 1])
            {
                mid--;
            }

            else
            {
                return mid_num;
            }


            if ((right - mid) % 2 == 1)
            {
                right = mid - 1;
            }

            else
            {
                left = mid + 1;
            }

            mid = (left + right) / 2;

            // System.out.println(left + "    " + right + "   " + mid);

            if (mid == left || mid == right)
            {
                if (left == right)
            return nums[mid];

        else if (nums[left] != nums[mid] && nums[mid] == nums[right])
        {
            return nums[left];
        }

        else
        {
            return nums[right];
        }
        
            }
        }

        if (left == right)
            return nums[mid];

        else if (nums[left] != nums[mid] && nums[mid] == nums[right])
        {
            return nums[left];
        }

        else
        {
            return nums[right];
        }
        
    }
}

