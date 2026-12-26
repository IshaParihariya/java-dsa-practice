class Solution 
{
    public int fun(int index,int[] arr,int target,int sum,int total,int[][] dp)
    {
        if(sum>=target)
        {
            return Math.abs(total-2*sum);
        }
        // if(index==arr.length-1)
        // {
        //     return Math.abs(total-2*sum);
        // }
        if(index>=arr.length)
        {
            return Math.abs(total-2*sum);
        }
        if(dp[index][sum]!=-1)
        {
            return dp[index][sum];
        }
        
        int choose=fun(index+1,arr,target,sum+arr[index],total,dp);

        int notChoose=fun(index+1,arr,target,sum,total,dp);

        dp[index][sum]=Math.min(choose,notChoose);

        return dp[index][sum];
    }

    public int minDifference(int[] arr, int n) 
    {
        if(arr.length==1)
        {
            return arr[0]; //invalid as two subsets cant be made
        }

        if(arr.length==2)
        {
            return Math.abs(arr[0]-arr[1]);
        }

        int sum=0;

        for(int i=0;i<arr.length;i++)
        {
            sum=sum+arr[i];
        }

        //now lets get to memorisation
        int[][] dp=new int[arr.length+1][sum/2+1];

        for(int i=0;i<dp.length;i++)
        {
            for(int j=0;j<dp[0].length;j++)
            {
                dp[i][j]=-1;
            }
        }

        return fun(0,arr,sum/2,0,sum,dp);
    }
}

public class TUF330 {
    
}
