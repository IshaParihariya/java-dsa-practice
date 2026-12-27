import java.util.Set;
import java.util.HashSet;

//aapproach 1:greedy

//THIS WONT WORK HERE 
//LIKE 
// text1 = "abc";
// text2 = "bac";
// class Solution 
// {

//     public int longestCommonSubsequence(String text1, String text2) 
//     {
//         if(text1.length()>text2.length())
//         {
//             //then we need to search in text1
//             //lets go with 2 pointers
//             int l=0;
//             int r=0;

//             Stack<Integer> stack=new Stack<>();

//             while(l<text1.length())
//             {
//                 if(text1.charAt(l)==text2.charAt(r))
//                 {
//                     //well and gud
//                     l++;
//                     r++;

//                     stack.push(l);
//                 }

//                 if(text1.charAt(l)!=text2.charAt(r))
//                 {
//                     l++;
//                 }

//                 if(l==text1.length())
//                 {
//                     if(r<text2.length())
//                     {
//                         //still left so get l from the stack
//                         l=stack.pop();
//                         //and make inrcement in r
//                         r++;
//                     }
//                 }


//             }
//         }
//     }
// }

// approach 2
//tle 
//we can use map for this where key would be index+str and set as value ryt 
//but still that would be taking too much space and time 
//so not down for it

class Solution 
{
    public Set<String> fun(int index,String text,Set<String> set,StringBuilder str)
    {
        if(index==text.length())
        {
            set.add(str.toString());

            return set; //cuz after getting to the last index we going to get the subsequence 
            //like either we chose the one not and all uk 
            //so yes we could have stored after each craetion 
            //but im choosing this
        }

        str.append(text.charAt(index)); //to choose 

        //set.add(str.toString()); //storing this

        fun(index+1,text,set,str); // choose the current char 

        str.deleteCharAt(str.length()-1); //to not choose //IMPORTANT 

        //set.add(str.toString()); //storing this here

        fun(index+1,text,set,str); // do not choose this char

        return set;
    }

    public int longestCommonSubsequence(String text1, String text2) 
    {
        //Set<Integer> set1=new HashSet<>();

        //StringBuilder str1=new StringBuilder("");
        

        Set<String> set1=fun(0,text1,new HashSet<String>(),new StringBuilder(""));// we can do this we can find subseuences for both
        //and get the largest common one ryt

        Set<String> set2=fun(0,text2,new HashSet<String>(),new StringBuilder(""));

        //then get largest common number from both the sets

        int len=Integer.MIN_VALUE;

        for(String str:set1)
        {
            if(set2.contains(str))
            {
                len=Math.max(len,str.length());
            }
        }

        


        return len;

    }
}

//approach 3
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
        if(index1==text1.length() || index2==text2.length())
        {
            return 0; //as even if come to an end we cant really form a common subsequence further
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

        choose=1+fun(index1+1,text1,index2+1,text2,dp);
        

        // str1.deleteCharAt(str1.length()-1);

        // str2.deleteCharAt(str2.length()-1);
        }

        

        int notChoose1=fun(index1+1,text1,index2,text2,dp);
        //we not need to necessarily move both the indeces at the same time

        int notChoose2=fun(index1,text1,index2+1,text2,dp);

        

        dp[index1][index2]= Math.max(choose,Math.max(notChoose1,notChoose2));

        return dp[index1][index2];
    }

    public int longestCommonSubsequence(String text1, String text2) 
    {

        int[][] dp=new int[text1.length()][text2.length()];

        for(int i=0;i<dp.length;i++)
        {
            Arrays.fill(dp[i],-1);
        }
        
        return fun(0,text1,0,text2,dp);
    }
}

public class Leetcode1143 {
    
}
