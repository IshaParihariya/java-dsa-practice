
package dynamicProgramming;
class Solution 
{
    public int fun(int stair,int[] arr,int[] cost,int N)
    {
        if(stair>=N)
        {
            //return from here as we have reached the top
            return 0;//no cost added
        }
        if(arr[stair]!=-1)
        {
            return arr[stair];
        }

        //note we need to store min the the arr not every value so..

        int oneStep=fun(stair+1,arr,cost,N); //one step 

        int twoStep=fun(stair+2,arr,cost,N); //two steps

        return arr[stair]=cost[stair]+Math.min(oneStep,twoStep); //add the stair's itself's cost as well
    }

    public int minCostClimbingStairs(int[] cost) 
    {
        int N=cost.length;

        int[] arr=new int[N];

        for(int i=0;i<arr.length;i++)
        {
            arr[i]=-1;
        }

        return Math.min(fun(0,arr,cost,N),fun(1,arr,cost,N)); //start from 0th stair and 1st stair with given costs
        
        
        /*
        NITE : if k steps we can take 
        
        int minCost = Integer.MAX_VALUE;

        for(int jump = 1; jump <= K; jump++)
        {
            if(stair + jump < N)
            {
                int currCost = fun(stair + jump, arr, cost, N, K);

                minCost = Math.min(minCost, currCost);
            }
        }

        return arr[stair] = cost[stair] + minCost;
        */
    }
}
public class Leetcode746 {
    
}
