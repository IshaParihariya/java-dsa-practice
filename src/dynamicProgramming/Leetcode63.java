
package dynamicProgramming;

class Solution63 
{
    public int fun(int row,int col,int m,int n,int[][] obstacleGrid,int[][] dp)
    {
        
        if(row>m || col>n)
        {
            return 0;
        }

        if(obstacleGrid[row][col]==1)
        {
            //obstacle
            return 0;
        }

        if(row==m && col==n && obstacleGrid[row][col]==0)
        {
            //means we reached to our destination
            return 1;
        }

        if(dp[row][col]!=-1)
        {
            return dp[row][col];
        }

        int down=fun(row+1,col,m,n,obstacleGrid,dp); //down

        int right=fun(row,col+1,m,n,obstacleGrid,dp); //right

        dp[row][col]=down+right;

        return dp[row][col];
    }

    public int uniquePathsWithObstacles(int[][] obstacleGrid) 
    {
        int m=obstacleGrid.length;

        int n=obstacleGrid[0].length;

        int[][] dp=new int[m][n];

        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                dp[i][j]=-1;
            }
        }

        int res=fun(0,0,m-1,n-1,obstacleGrid,dp); //start from [0,0] -> [m,n]

        return res;
    }
}
public class Leetcode63 {
    
}
