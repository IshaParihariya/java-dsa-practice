
import java.util.Collections;
import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Set;

class Solution 
{
    public int thirdMax(int[] nums) 
    {
        //pq and set both as distinct and in ascending order we need this in order to get the largest and distinct element 

        

        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());

        Set<Integer> set=new HashSet<>();

        for(int i=0;i<nums.length;i++)
        {
            if(set.add(nums[i]))
            {
                pq.offer(nums[i]);
            }
        } 

        if(pq.size()>=3)
        {
            pq.poll(); 
            pq.poll();
            return pq.poll(); //third distinct max one
        }

        return pq.poll();//else 1st max one 
               
    }
}