//this problem is not on leetcode
//u can find it on take u forward and GeeksForGeeks 

package dynamicProgramming;

class Solution123
{
    //we are having 3 tasks at indeces 0,1,2
    
     public int fun1(int index,int[][] nums,int lastPicked,int[][] dp)
    {
       if(index<0)
       {
           return 0;
       }
       if(dp[index][lastPicked]!=-1)
       {
           return dp[index][lastPicked];
       }
       
       int pick0 = 0, pick1 = 0, pick2 = 0;

              //now need to look into how i can make this work
       //by making sure we dont pick the same index elem for adjacent ones
       if(lastPicked==0)
       {
            pick1 = nums[index][1] + fun1(index - 1,nums,1,dp);
       
            pick2 = nums[index][2]+ fun1(index-1,nums,2,dp);
       }
       else if(lastPicked==1)
       {
            pick0 = nums[index][0]+ fun1(index-1,nums,0,dp);
           
            pick2 = nums[index][2]+ fun1(index-1,nums,2,dp);
       }
       else
       {
            pick0 = nums[index][0]+ fun1(index-1,nums,0,dp);
       
            pick1 = nums[index][1] + fun1(index - 1,nums,1,dp);
       }
       
       dp[index][lastPicked]=Math.max(pick0,Math.max(pick1, pick2));
       
       return dp[index][lastPicked];
    }
    
    public int fun(int index,int[][] nums,int[][] dp)
    {
       if(index<0)
       {
           return 0;
       }
       
       //now need to look into how i can make this work
       //by making sure we dont pick the same index elem for adjacent ones
       
       int pick0 = nums[index][0]+ fun1(index-1,nums,0,dp);
       
       int pick1 = nums[index][1] + fun1(index - 1,nums,1,dp);
       
       int pick2 = nums[index][2]+ fun1(index-1,nums,2,dp);
       
       return Math.max(pick0,Math.max(pick1, pick2));
    }
    
    public int getMax1()
    {
       //we will be starting from last index of the array
        //fun(n);
        int[][] nums=new int[4][3];
        
        nums[0][0]=10;
        nums[0][1]=50;
        nums[0][2]=1;
        
        nums[1][0]=5;
        nums[1][1]=100;
        nums[1][2]=11;
        
        nums[2][0]=6;
        nums[2][1]=200;
        nums[2][2]=21;
        
        nums[3][0]=4;
        nums[3][1]=101;
        nums[3][2]=20;
        
        //now memorisation for this problem
        int[][] dp=new int[4][3];
        
        for(int i=0;i<dp.length;i++)
        {
            for(int j=0;j<dp[0].length;j++)
            {
                dp[i][j]=-1;
            }
        }
        
        int res=fun(3,nums,dp);
        
        return res;
    }
}

public class GFGNinjasTraining 
{
    public static void main(String[] args)
    {
     
    Solution123 sol=new Solution123();
    
    int res=sol.getMax1();
    
    System.out.println(res);
    }
}
