

public class GFGPrintLCS {
    
    

    public static String fun(int index1,String s1,int index2,String s2,String[][] dp)
    {
        if(index1==s1.length() || index2==s2.length())
        {
            return "";
        }

        if(dp[index1][index2]!=null)
        {
            return dp[index1][index2];
        }

        String choose="";

        if(s1.charAt(index1)==s2.charAt(index2))
        {
            char curr=s1.charAt(index1);

            choose=curr+fun(index1+1,s1,index2+1,s2,dp);
        }

        String nc1=fun(index1+1,s1,index2,s2,dp);

        String nc2=fun(index1,s1,index2+1,s2,dp);

        if(choose.length()>=nc1.length() && choose.length()>=nc2.length())
        {
            dp[index1][index2]= choose;

            return dp[index1][index2];
        }

        if(nc1.length()>=nc2.length())
        {
            dp[index1][index2]= nc1;

            return dp[index1][index2];

        }

        dp[index1][index2]= nc2;

        return dp[index1][index2];



    }
    public static String findLCS(int n, int m, String s1, String s2)
    {
        String[][] dp=new String[s1.length()][s2.length()];

        

        return fun(0,s1,0,s2,dp);
    }

    
}
