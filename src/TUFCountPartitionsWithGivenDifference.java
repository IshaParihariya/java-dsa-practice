class Solution 
{
    public int fun(int index, int[] arr,int sum1,int sum2,int diff,int[][] dp)
    {
        
        if(index>=arr.length)
        {
            if(sum1>=sum2)
        {
            if(sum1-sum2==diff)
            {
                return 1;
            }

            //idk if i should return 0 from here kinda confused
            //then i think we should continue yes we should as there can be more cases there so
        }
            return 0;
        }

        if(dp[index][sum1]!=-1)
        {
            return dp[index][sum1];
        }

        int choose=fun(index+1,arr,sum1+arr[index],sum2,diff,dp);

        int notChoose=fun(index+1,arr,sum1,sum2+arr[index],diff,dp); //not choosing for sum1 but chose for sum2

        dp[index][sum1]= (choose+notChoose)%1000000007;

        return dp[index][sum1];
    }
 public int countPartitions(int n, int diff, int[] arr) 
 {
    int sum=0;

    for(int i=0;i<arr.length;i++)
    {
        sum=sum+arr[i];
    }

    

 //as sum1>=sum2 that is our condition here which has to be fulfilled

    int[][] dp=new int[arr.length][sum+1];

    for(int i=0;i<dp.length;i++)
    {
        for(int j=0;j<dp[0].length;j++)
        {
            dp[i][j]=-1;
        }
    }

    return fun(0,arr,0,0,diff,dp);     
 }
}

public class TUFCountPartitionsWithGivenDifference {
    
}
