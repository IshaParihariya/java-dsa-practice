class Solution 
{
    public int minimumMoves(String s) 
    {
        int count=0;

       for(int i=0;i<s.length();i++)
       {
        if(i<s.length() && s.charAt(i)=='X')
        {
            count++;
            i=i+2;
        }
       }

       return count;
        
    }
}
public class Leetcode2027 {
    
}
