class Solution 
{
    public int fun(int index1,String text1,int index2,String text2,int[][] dp)
    {
        // if(str1.toString().equals(str2.toString()))
        // {
        //     // return str1.length();
        //     //i cannot just return from here
        //     //there can be more common subsequences further so


        // }
        if(index1>index2)
        {
            return 0; //as even if come to an end we cant really form a common subsequence further
        }
        if(index1==index2)
        {
            return 1; //matched one
        }

        if(dp[index1][index2]!=-1)
        {
            return dp[index1][index2];
        }

        int choose=Integer.MIN_VALUE;

        if(text1.charAt(index1)==text2.charAt(index2))
        {

        // str1.append(text1.charAt(index1));

        // str2.append(text2.charAt(index2));

        choose=2+fun(index1+1,text1,index2-1,text2,dp); //here 2 as we mattching one from the start and another one from the end
        

        // str1.deleteCharAt(str1.length()-1);

        // str2.deleteCharAt(str2.length()-1);
        }

        

        int notChoose1=fun(index1+1,text1,index2,text2,dp);
        //we not need to necessarily move both the indeces at the same time

        int notChoose2=fun(index1,text1,index2-1,text2,dp);

        

        dp[index1][index2]= Math.max(choose,Math.max(notChoose1,notChoose2));

        return dp[index1][index2];
    }

    public int longestPalindromeSubseq(String s) 
    {
        int[][] dp=new int[s.length()][s.length()];

        for(int i=0;i<dp.length;i++)
        {
            Arrays.fill(dp[i],-1);
        }
        
        return fun(0,s,s.length()-1,s,dp);
    }
}
public class Leetcode516 {
    
}
