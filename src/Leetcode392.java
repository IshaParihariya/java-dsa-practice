class Solution
{
    public boolean isSubsequence(String s, String t) 
    {
        int l=0;
        int r=0;

        while(l<s.length() && r<t.length())
        {
            if(s.charAt(l)==t.charAt(r))
            {
                l++;

                r++;
            }
            else
            {
                r++;
            }
        }

        if(l==s.length())
        {
            return true;
        }

        return false;


    }
}
//TLE FOR THIS ONE!!
// class Solution {

//     public boolean fun(int index,StringBuilder str,String s,String t,Map<String,Boolean> dp)
//     {

//         if(str.length() > s.length())
//         {
//             return false;
//         }

//         if(str.toString().equals(s))
//         {
//             return true;
//         }

//         if(index>=t.length())
//         {
//             return false;
//         }

//         String key=index+"_"+str.toString();

//         if(dp.containsKey(key))
//         {
//             return dp.get(key);
//         }
//         //here is the catch StringBuilder is mutable so if ur changing it then the original one is being changed
//         //so we need to backtrack
//         str.append(t.charAt(index));

//         boolean choose=fun(index+1,str,s,t,dp);

//         //now make the changes bcktrack
//         str.deleteCharAt(str.length()-1);

//         boolean notChoose=fun(index+1,str,s,t,dp);

//         boolean res=choose || notChoose;

//         //NOW THIS IS SOME UNIQUE SOLUTION THAT WE DOING RN
//         //  String key=index+"_"+str.toString();

//         dp.put(key,res);

//         return res;
//     }
//     public boolean isSubsequence(String s, String t) 
//     {
//         //we can either generate all possible subseq or just do store index with the char

//         StringBuilder str=new StringBuilder("");

//         //lets do memorisation as tle
//         Map<String,Boolean> dp=new HashMap<>();


//         return fun(0,str,s,t,dp);
        
//     }
// }
public class Leetcode392 {
    
}
