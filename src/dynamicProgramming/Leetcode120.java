
package dynamicProgramming;

import java.util.Arrays;
import java.util.List;

//tabulation
class Solution120 
{
    public int minimumTotal(List<List<Integer>> triangle) 
    {

        int n = triangle.size();

        int[][] dp = new int[n][n];

        
        for(int j = 0; j < n; j++) 
        {
            dp[n-1][j] = triangle.get(n-1).get(j);
        }

        
        for(int i = n-2; i >= 0; i--) 
        {
            for(int j = 0; j <= i; j++) 
            {

                int down = dp[i+1][j];

                int diagonal = dp[i+1][j+1];

                dp[i][j] = triangle.get(i).get(j)
                         + Math.min(down, diagonal);
            }
        }

        return dp[0][0];
    }
}

//memorisation
// class Solution 
// {
//     public int fun(int row, int col, List<List<Integer>> triangle, int[][] dp)
//     {   
//         if(row == triangle.size()-1)
//         {
//             return triangle.get(row).get(col);
//         }

//         if(dp[row][col] != -1)
//         {
//             return dp[row][col];
//         }

//         // Go down
//         int down = fun(row+1, col, triangle, dp);

//         // Go diagonally down-right
//         int downright = fun(row+1, col+1, triangle, dp);

//         dp[row][col] = triangle.get(row).get(col) +
//                        Math.min(down, downright);

//         return dp[row][col];
//     }

//     public int minimumTotal(List<List<Integer>> triangle) 
//     {
//         int n = triangle.size();

//         int[][] dp = new int[n][n];

//         // Initialize with -1
//         for(int i = 0; i < n; i++)
//         {
//             Arrays.fill(dp[i], -1);
//         }

//         return fun(0, 0, triangle, dp);
//     }
// }

// class Solution 
// {
//     public int fun(int row,int col,List<List<Integer>> triangle,List<List<Integer>> dp)
//     {   
//         if(row==triangle.size()-1)
//         {
//             //means we have reached the end now
//             return triangle.get(row).get(col);
//         }
//         if(dp.get(row).get(col)!=-1)
//         {
//             return dp.get(row).get(col);
//         }

//         //we can either go down or go down and move right
//         int down=fun(row+1,col,triangle,dp);

//         int downright=fun(row+1,col+1,triangle,dp);

//          dp.get(row).set(col,(triangle.get(row).get(col)+Math.min(down,downright))); //updation at whtever index


//         return dp.get(row).get(col);
        
//     }
//     public int minimumTotal(List<List<Integer>> triangle) 
//     {
//         //if length one 
//         if(triangle.size()==1)
//         {
//             return triangle.get(0).get(0);
//         }

//         List<List<Integer>> dp=new ArrayList<>();

//         for(int i=0;i<triangle.size();i++)
//         {
//             List<Integer> temp=new ArrayList<>();
//             for(int j=0;j<triangle.get(i).size();j++)
//             {
//                 temp.add(-1);
//             }

//             dp.add(temp);
//         }

//         int res=fun(0,0,triangle,dp); //started from 0th index list

//         return res;
//     } 
// }
//class Solution120 
//{
//    public int minimumTotal(List<List<Integer>> triangle) 
//    {
//
//        int n = triangle.size();
//
//        int[][] dp = new int[n][n];
//
//        
//        for(int j = 0; j < n; j++) 
//        {
//            dp[n-1][j] = triangle.get(n-1).get(j);
//        }
//
//        
//        for(int i = n-2; i >= 0; i--) 
//        {
//            for(int j = 0; j <= i; j++) 
//            {
//
//                int down = dp[i+1][j];
//
//                int diagonal = dp[i+1][j+1];
//
//                dp[i][j] = triangle.get(i).get(j)
//                         + Math.min(down, diagonal);
//            }
//        }
//
//        return dp[0][0];
//    }
//}
//class Solution 
//{
//    public int fun(int row, int col, List<List<Integer>> triangle, int[][] dp)
//    {   
//        if(row == triangle.size()-1)
//        {
//            return triangle.get(row).get(col);
//        }
//
//        if(dp[row][col] != -1)
//        {
//            return dp[row][col];
//        }
//
//        // Go down
//        int down = fun(row+1, col, triangle, dp);
//
//        // Go diagonally down-right
//        int downright = fun(row+1, col+1, triangle, dp);
//
//        dp[row][col] = triangle.get(row).get(col) +
//                       Math.min(down, downright);
//
//        return dp[row][col];
//    }
//
//    public int minimumTotal(List<List<Integer>> triangle) 
//    {
//        int n = triangle.size();
//
//        int[][] dp = new int[n][n];
//
//        // Initialize with -1
//        for(int i = 0; i < n; i++)
//        {
//            Arrays.fill(dp[i], -1);
//        }
//
//        return fun(0, 0, triangle, dp);
//    }
//}

// class Solution 
// {
//     public int fun(int row,int col,List<List<Integer>> triangle,List<List<Integer>> dp)
//     {   
//         if(row==triangle.size()-1)
//         {
//             //means we have reached the end now
//             return triangle.get(row).get(col);
//         }
//         if(dp.get(row).get(col)!=-1)
//         {
//             return dp.get(row).get(col);
//         }

//         //we can either go down or go down and move right
//         int down=fun(row+1,col,triangle,dp);

//         int downright=fun(row+1,col+1,triangle,dp);

//          dp.get(row).set(col,(triangle.get(row).get(col)+Math.min(down,downright))); //updation at whtever index


// return dp.get(row).get(col);
        
//     }
//     public int minimumTotal(List<List<Integer>> triangle) 
//     {
//         //if length one 
//         if(triangle.size()==1)
//         {
//             return triangle.get(0).get(0);
//         }

//         List<List<Integer>> dp=new ArrayList<>();

//         for(int i=0;i<triangle.size();i++)
//         {
//             List<Integer> temp=new ArrayList<>();
//             for(int j=0;j<triangle.get(i).size();j++)
//             {
//                 temp.add(-1);
//             }

//             dp.add(temp);
//         }

//         int res=fun(0,0,triangle,dp); //started from 0th index list

//         return res;
//     } 
// }
public class Leetcode120 
{
    
}
