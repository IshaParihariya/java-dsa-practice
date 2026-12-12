
package dynamicProgramming;

class Solution62 
{
    public int fun(int row,int col,int m,int n,int[][] dp)
    {
        if(row>m || col>n)
        {
            return 0;
        }

        if(row==m && col==n)
        {
            //means we reached to our destination
            return 1;
        }

        if(dp[row][col]!=-1)
        {
            return dp[row][col];
        }

        int down=fun(row+1,col,m,n,dp); //down

        int right=fun(row,col+1,m,n,dp); //right

        dp[row][col]=down+right;

        return dp[row][col];
    }

    public int uniquePaths(int m, int n) 
    {
        int[][] dp=new int[m][n];

        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                dp[i][j]=-1;
            }
        }

        int res=fun(0,0,m-1,n-1,dp); //start from [0,0] -> [m,n]

        return res;
    }
}
public class Leetcode62 {
    
}
