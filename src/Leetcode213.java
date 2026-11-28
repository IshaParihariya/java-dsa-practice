class Solution 
{
    public int rob(int[] nums) 
    {
        if(nums.length==1)
        {
            return nums[0];
        }

        //if nums.length==2
        if(nums.length==2)
        {
            return Math.max(nums[0],nums[1]);
        }

        if(nums.length==3)
        {
            int maxi=nums[0];

            for(int i=1;i<3;i++)
            {
                maxi=Math.max(nums[i],maxi);
            }

            return maxi;
        }

        int sum=0;

        int sum1=0;

        int sum2=0;

        //for greater ones
        if(nums.length%2==0)
        {
            for(int i=0;i<nums.length;i++)
            {
                if(i%2==0)
                {
                    //even case
                    sum1=sum1+nums[i];
                }
                else 
                {
                    //odd case
                    sum2=sum2+nums[i];
                }
            }

            sum=Math.max(sum1,sum2);

            return sum;
        }
        else
        {
            //odd length case
            for(int i=0;i<nums.length-1;i++)
            {
                if(i%2==0 && i!=nums.length-1)
                {
                    //even case
                    sum1=sum1+nums[i];

                }
                else
                {
                    //odd case
                    if(i!=nums.length-1 || i!=nums.length-2)
                    {
                    sum2=sum2+nums[i];
                    }
                    else
                    {
                        sum2=sum2+Math.max(nums[nums.length-1],nums[nums.length-2]);
                    }
                }
            }

            return Math.max(sum1,sum2);
        }

        
    }
}
public class Leetcode213 {
    
}
