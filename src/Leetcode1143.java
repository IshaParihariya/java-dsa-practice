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

public class Leetcode1143 {
    
}
