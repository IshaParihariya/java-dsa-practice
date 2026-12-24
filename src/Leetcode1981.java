// class Solution 
// {
//     public int fun(int row,int col,int[][] mat,int target,int sum,int[][] dp)
//     {
//         if(row==mat.length)
//         {
//             return Math.abs(sum-target);
//         }

//         if(dp[row][col][sum]!=-1)
//         {
//             return dp[row][col][sum];
//         }
        

//         // int sum=0;

//         int mini=Integer.MAX_VALUE;

//         for(int k=0;k<mat[0].length;k++)
//         {
//             mini=Math.min(fun(row+1,k,mat,target,sum+mat[row][col],dp),mini);
//         }

//         dp[row][col][sum]= mini;

//         return dp[row][col][sum];



//         //im confused about how to use sum here 
//         // i need to return sum each time after it gets all the elems sum indiviaully 
//         //then we can use it in out main method and do abs thing there 
//     }

//     public int minimizeTheDifference(int[][] mat, int target) 
//     {
//         int mini=Integer.MAX_VALUE;

//         int[][][] dp=new int[mat.length][mat[0].length][70 * mat.length + 1];

//         //to fill 3 d array with -1
// //         for(int i = 0; i < dp.length; i++)
// // {
// //     for(int j = 0; j < dp[i].length; j++)
// //     {
// //         Arrays.fill(dp[i][j], -1);
// //     }
// // }

//         for(int i=0;i<mat[0].length;i++)
//         {
//             mini=Math.min(fun(0,i,mat,target,0,dp),mini);
//         }

//         return mini;


//     }
// }
//OPTIMISATION
//removed col from earlier solution where we were getting tle 
//because we are going through each col for each row 
//so we simply removed col from there
//this observation made it done with lesser memory and time
import java.util.*;

class Solution 
{
    public int fun(int row, int[][] mat, int target, int sum, int[][] dp)
    {
        if(row == mat.length)
        {
            return Math.abs(sum - target);
        }

        if(dp[row][sum] != -1)
        {
            return dp[row][sum];
        }

        int mini = Integer.MAX_VALUE;

        for(int k = 0; k < mat[0].length; k++)
        {
            int ans = fun(row + 1, mat, target,
                          sum + mat[row][k], dp);

            mini = Math.min(mini, ans);

            if(mini == 0)
                break;
        }

        return dp[row][sum] = mini;
    }

    public int minimizeTheDifference(int[][] mat, int target) 
    {
        int m = mat.length;

        int[][] dp = new int[m][70 * m + 1];

        for(int[] a : dp)
        {
            Arrays.fill(a, -1);
        }

        return fun(0, mat, target, 0, dp);
    }
}
public class Leetcode1981 {
    
}
