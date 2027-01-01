//very easy actually
class Solution344 
{
    public void reverseString(char[] s) 
    {
        for(int i=0;i<(s.length)/2;i++)
        {
            char temp=s[i];

            s[i]=s[s.length-1-i];

            s[s.length-1-i]=temp;
        }
    }
}
public class Leetcode344 {
    
}
