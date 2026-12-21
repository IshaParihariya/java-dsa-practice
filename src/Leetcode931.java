class Solution 
{
    public int fun(int row,int col,int[][] matrix,boolean[][] vis,int[][] dp)
    {
        if(col<0 || row>matrix.length-1 || col>matrix.length-1 )
        {
            return Integer.MAX_VALUE;
        }

        if(row==matrix.length-1)
        {
            return matrix[row][col];
        }

        if(vis[row][col]) //if true then..
        {
            return dp[row][col];
        }
        
        
        int a=fun(row+1,col-1,matrix,vis,dp);

        int b=fun(row+1,col,matrix,vis,dp);

        int c=fun(row+1,col+1,matrix,vis,dp);

        int mini=Math.min(a,Math.min(b,c));

        if(mini==Integer.MAX_VALUE)
        {
            return Integer.MAX_VALUE; //overflow could have happened here so
        }

        dp[row][col]= matrix[row][col]+mini;
        vis[row][col]=true;

        return dp[row][col];
    }
    public int minFallingPathSum(int[][] matrix) 
    {
        int[][] dp=new int[matrix.length][matrix.length];

        boolean[][] vis=new boolean[matrix.length][matrix.length]; //marking visited ones
        //as there can be egavtive values as well in the matrix and hence in dp
        //so we will decide on basis of vis boolean array

        int result=Integer.MAX_VALUE;

        for(int i=0;i<matrix.length;i++)
        {
            result=Math.min(fun(0,i,matrix,vis,dp),result);
        }

        return result;
    }
}
public class Leetcode931 {
    
}
