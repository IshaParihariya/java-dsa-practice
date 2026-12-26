class Solution 
{
    public int fun(int index,int[] arr,int k,int[][] dp)
    {
        
        if(k<0)
        {
            return 0;
        }
        if(index>=arr.length)
        {
            if(k==0)
        {
            return 1;
        }
            return 0;
        }
        if(dp[index][k]!=-1)
        {
            return dp[index][k];
        }

        int choose=0;

        if(arr[index]<=k)
        {
            choose=fun(index+1,arr,k-arr[index],dp);
        }

        int notChoose=fun(index+1,arr,k,dp);

        dp[index][k] = (choose + notChoose) % 1000000007;

        return dp[index][k];
    }
    public int perfectSum(int[] arr, int k) 
    {
        int[][] dp=new int[arr.length][k+1];

        for(int i=0;i<dp.length;i++)
        {
            for(int j=0;j<dp[0].length;j++)
            {
                dp[i][j]=-1;
            }
        }

        return fun(0,arr,k,dp);
    }
}


public class TUF731 {
    
}
