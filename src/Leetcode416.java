class Solution 
{
    public boolean fun(int index,int sum,int k1,int[] arr,Boolean[][] dp)
    {

        if(k1>sum/2)
        {
            return false;
        }

        if(k1==sum/2)
        {
            return true;
            //found one subsequence
        }
        //base cases
        if(index>=arr.length)
        {
            return false;
        }

        if(arr[index]==sum/2)
        {
            return true;
        }
        
        if(dp[index][k1]!=null)
        {
            return dp[index][k1];
        }

        //chose an elem 
        boolean choosen=fun(index+1,sum,k1+arr[index],arr,dp);

        //do not choose the elem
        boolean notChoosen=fun(index+1,sum,k1,arr,dp);

        dp[index][k1]= (choosen||notChoosen);

        return dp[index][k1];

    }
    public boolean canPartition(int[] nums) 
    {
        if(nums.length==1)
        {
            return false;
        }
        if(nums.length==2)
        {
            if(nums[0]==nums[1])
            {
               return true;
            }
            return false;
        }

        int sum=0;

        for(int i=0;i<nums.length;i++)
        {
            sum=sum+nums[i];
        }

        if(sum%2!=0)
        {
            return false; //fs not gonn return true
            //As sum/2 = sum1 = sum2 => sum = 2*sum1 = 2*sum2
            //sum is total sum 
            //sum1 is sum of subaray 1 
            //sum2 is sum of subarray 2
        }

        Boolean[][] dp=new Boolean[nums.length][sum/2+1]; //taking for index and k1 value for 


        //now for length > 2  and even sum cases
        return fun(0,sum,0,nums,dp);

    }
}
public class Leetcode416 {
    
}
