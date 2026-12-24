class Solution 
{
    public int countSegments(String s) 
    {
        if(s.length()==0)
        {
            return 0;
        }

        
        int count=0;

        for(int i=1;i<s.length();i++)
        {
            if(s.charAt(i)!=' ' && (s.charAt(i-1)==' ' || i==0))
            {
                count++;
            }
        }

        if(s.charAt(0)!=' ')
        {
            count++;
        }

        return count;

        // if(s.trim().isEmpty())
        // {
        //     return 0;
        // }

        // String[] arr=s.split(" ");

        // return arr.length;
    }
}
public class Leetcode434 {
    
}
