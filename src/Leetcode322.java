//infinite supplies pattern bro
class Solution 
{
    public int fun(int index,int[] coins,int amount,int[][] dp)
    {
        if(amount==0)
        {
            return 0; //as there are infinite possibilities 
        }
        
        if(index>=coins.length)
        {
        //futher no chance

        return (int) 1e8;

        }

        if(dp[index][amount]!=-1)
        {
            return dp[index][amount];
        }

        int choose=(int) 1e8;
        
        if(amount>=coins[index])
        {
            choose=1+fun(index,coins,amount-coins[index],dp);
            //but even when we are choosing we can either move to the next one 
            //or can keep choosing the same elem 
            //in that case -> choose=fun(index,coins,amount-coins[index]);
        }

        int notChoose=fun(index+1,coins,amount,dp); //if not choosing means okay 
        //for now we are not choosing but later on we can loose some like that

        //need to get the minimum number here

        dp[index][amount]= Math.min(choose,notChoose);

        return dp[index][amount];
    }

    public int coinChange(int[] coins, int amount) 
    {
        // if(coins.length==1)
        // {
        //     if(amount<coins[0])
        //     {
        //         if(amount==0)
        //         {
        //             return 0;
        //         }

        //         return -1;
        //     }
        //     if(amount==coins[0])
        //     {
        //         return 1;
        //     }

        // } 
        int[][] dp=new int[coins.length][amount+1];

        for(int i=0;i<dp.length;i++)
        {
            //Arrays.fill(coins[i],-1);
            for(int j=0;j<dp[0].length;j++)
            {
                dp[i][j]=-1;
            }
        }
        
        int ans=fun(0,coins,amount,dp);

        if(ans>=(int)1e8)
        {
            return -1; //amount couldnt be made with any number of coins
            //assuming the number of coins would not be this large
        }

        return ans;
    }
}
public class Leetcode322 {
    
}
