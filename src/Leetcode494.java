class Solution 
{
    public int fun(int index,int[] nums,int target,int sum,int[][] dp,int total)
    {
        if(index==nums.length)
        {
            if(sum==target)
            {
                return 1;
            }

            return 0;
        }

        if(dp[index][sum+total]!=-1)
        {
            return dp[index][sum+total];
        }

        int plus=fun(index+1,nums,target,sum+nums[index],dp,total); //we choosing plus sign

        int minus=fun(index+1,nums,target,sum-nums[index],dp,total); //we choosing minus sign

        dp[index][sum+total]= plus+minus;

        return dp[index][sum+total];
    }
    public int findTargetSumWays(int[] nums, int target) 
    {
        int total = 0;

for(int x : nums)
{
    total += x;
}

        int[][] dp=new int[nums.length][(2*total)+1];

        for(int i=0;i<dp.length;i++)
        {
            Arrays.fill(dp[i],-1);
        }

        
        int ans1=fun(1,nums,target,0+nums[0],dp,total);

        int ans2=fun(1,nums,target,0-nums[0],dp,total);

        return ans1+ans2;
        
    }
}
public class Leetcode494 {
    
}
