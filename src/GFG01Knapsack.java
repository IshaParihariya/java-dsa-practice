class Solution 
{
    public int fun(int index,int cap,int[] val,int[] wt,int[][] dp)
    {
        if(index>=val.length)
        {
            return 0;
        }
        
        if(dp[index][cap]!=-1)
        {
            return dp[index][cap];
        }
        
        int choose=0;
        
        if(cap>=wt[index])
        {
            choose=val[index]+fun(index+1,cap-wt[index],val,wt,dp);
            //here we are choosing 
        }
        
        int notChoose=fun(index+1,cap,val,wt,dp); //not choosing so no worries 
        
        dp[index][cap]= Math.max(choose,notChoose);
        
        return dp[index][cap];
    }
    public int knapsack(int W, int val[], int wt[]) 
    {
        int[][] dp=new int[val.length][W+1];
        
        for(int i=0;i<dp.length;i++)
        {
            Arrays.fill(dp[i],-1);
        }
        
        return fun(0,W,val,wt,dp);
    }
}

public class GFG01Knapsack {
    
}
