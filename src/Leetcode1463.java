class Solution 
{
    public int fun(int i,int j1,int j2,int[][] grid,int[][][] dp)
    {
        //i1,j1 row col for robot 1
        //i2,j2 row col for robot 2
        //ut also i1==i2 as both robots will be moving to the next row
        //so rows gonn' be same for both


        if(j1<0 || j2<0 || j1>=grid[0].length || j2>=grid[0].length)
        {
            return (int)-1e8; //column does not exist
            //-1e8 = 1,00,000,000 -> minus 10 crore
            //could have returned Integer.MIN_VALUE
            //but overflow can happen if we adding integer further so safe one
        }

        if(i==grid.length-1)
        {
            //last row so dont go futher 
            //i1==i2==i
            if(j1==j2)
            {
                //means both choosing the same berries 
                //so return only once
                return grid[i][j1]; 
            }
            //means both are not taking same berries
            return grid[i][j1]+grid[i][j2];
        }

        if(dp[i][j1][j2]!=-1)
        {
            return dp[i][j1][j2];
        }

        

        //there are different possibilities
        //like robots can move like this (i + 1, j - 1), (i + 1, j), or (i + 1, j + 1)
        //taking all possible cases
        //9 cases in total
        // fun(i+1,j-1,j-1,grid);

        // fun(i+1,j-1,j,grid);

        // fun(i+1,j-1,j+1,grid);

        // fun(i+1,j,j-1,grid);

        // fun(i+1,j,j,grid);

        // fun(i+1,j,j+1,grid);

        // fun(i+1,j+1,j-1,grid);

        // fun(i+1,j+1,j,grid);

        // fun(i+1,j+1,j+1,grid);

        //we can use for loop instead
        int maxi=0; // each time we would be needing this

        for(int k=-1;k<=1;k++)
        {
            for(int l=-1;l<=1;l++)
            {
                //that above case is when i==m-1
                //we need that here as well
                // if(j1==j2)
                // {
                    //only one will be added
                    maxi=Math.max(fun(i+1,j1+k,j2+l,grid,dp),maxi);
                    //we should not add the same cherries over and over
                // }
                // else
                // {
                    //maxi=grid[i][j1]+grid[i][j2]+Math.max(fun(i+1,j1+k,j2+l,grid,dp),maxi);
            // }
            }
        }

        int cherries=0;

        if(j1==j2)
        {
            cherries=grid[i][j1];

        }
        else
        {
            cherries=grid[i][j1]+grid[i][j2];
        }

        dp[i][j1][j2]= maxi+cherries;

        return dp[i][j1][j2];


    }

    public int cherryPickup(int[][] grid) 
    {
        int rows=grid.length;

        int cols=grid[0].length;

        //int maxi=0;

        //as we are not having any negative values
        int[][][] dp=new int[rows][cols][cols];

        for(int i=0;i<rows;i++)
        {
            for(int j=0;j<cols;j++)
            {
               for(int k = 0; k < cols; k++)
                {
                    dp[i][j][k] = -1;
                }
            }
        }

        int result=fun(0,0,cols-1,grid,dp);
        //robot 1 starting at 0,0
        //robot 2 starting from 0,cols-1

        return result;
    }
}
public class Leetcode1463 {
    
}
