//one solution coukd be find the longest common subseq 
//this can be done with dp
//or simply check which who is having and count
class Solution 
{
    public int fun(int index1,int index2,String word1,String word2,int[][] dp)
    {
        if(index1==word1.length() || index2==word2.length())
        {
            return 0;
        }

        if( dp[index1][index2]!=-1)
        {
            return  dp[index1][index2];
        }

        int count=-(int)1e8; //as we want min

        if(word1.charAt(index1)==word2.charAt(index2))
        {
            count=1+fun(index1+1,index2+1,word1,word2,dp);
        }

        //else make increment in index1 or index2
        int nc1=fun(index1,index2+1,word1,word2,dp);

        int nc2=fun(index1+1,index2,word1,word2,dp);

        dp[index1][index2]=Math.max(count,Math.max(nc1,nc2));

        return  dp[index1][index2];
    }
    public int minDistance(String word1, String word2) 
    {
        int[][] dp=new int[word1.length()][word2.length()];

        for(int i=0;i<dp.length;i++)
        {
            Arrays.fill(dp[i],-1);
        }

        int mini=fun(0,0,word1,word2,dp);

        return (word1.length()+word2.length())-2*mini;
    }
}
public class Leetcode583 {
    
}
