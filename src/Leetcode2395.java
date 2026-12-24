import java.util.*;

class Solution 
{
    public boolean findSubarrays(int[] nums) 
    {
        Set<Integer> set=new HashSet<>();

        for(int i=1;i<nums.length;i++)
        {
            int sum=nums[i]+nums[i-1];

            if(!set.add(sum))
            {
                //means this is the secound one now 
                return true;
            }
        }

        //else till end just return false
        return false;
    }
}
public class Leetcode2395 {
    
}
