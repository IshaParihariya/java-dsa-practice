/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dynamicProgramming;

class Solution64 
{
    public int fun(int row,int col,int m,int n,int[][] grid,int[][] dp)
    {
        if(row>m || col>n)
        {
            //this doesnt exists
            return Integer.MAX_VALUE;
        }
        if(row==m && col==n)
        {
            //we have reached to our destination
            return grid[row][col]; 
        }
        if(dp[row][col]!=-1)
        {
            return dp[row][col];
        }

        int down=fun(row+1,col,m,n,grid,dp); //move downwards

        int right=fun(row,col+1,m,n,grid,dp); //move in the right direction

        int mini=Math.min(down,right);

        dp[row][col]=grid[row][col]+(mini == Integer.MAX_VALUE ? 0 : mini);

        return dp[row][col];
    }

    public int minPathSum(int[][] grid) 
    {
        int[][] dp=new int[grid.length][grid[0].length]; 

        for(int i=0;i<dp.length;i++)
        {
            for(int j=0;j<grid[0].length;j++)
            {
                dp[i][j]=-1;
            }
        }

        int res=fun(0,0,grid.length-1,grid[0].length-1,grid,dp);

        return res;
    }
}
public class Leetcode64 
{
    
}
