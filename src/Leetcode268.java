
import java.util.HashSet;
import java.util.Set;

class Solution 
{
    public int missingNumber(int[] nums) 
    {
        Set<Integer> set=new HashSet<>();

        for(int i=0;i<nums.length;i++)
        {
            set.add(nums[i]);
        }

        for(int i = 0; i <= nums.length; i++)
        {
            if(!set.contains(i))
            {
                return i;
            }
        }

        // int i=0;

        //NOTE : WHY THIS DIDNT WORK 
        //for(Integer num : set) -> follows the Set's iteration order.

        // for(Integer n:set)
        // {
        //     if(!set.contains(i))
        //     {
        //         return i;
        //     }

        //     i++;
        // }

        return -1;
        
    }
}
public class Leetcode268 {
    
}
