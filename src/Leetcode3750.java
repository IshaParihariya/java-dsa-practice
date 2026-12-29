class Solution3750
{
    public int minimumFlips(int n) 
    {
        String s=Integer.toBinaryString(n);

        StringBuilder sr=new StringBuilder(s);

        if(sr.reverse().toString().equals(s))
        {
            return 0;
        }

        //not equals case here

        int nr=Integer.parseInt(sr.toString(),2);

        int m=nr^n; //xor will give us the result

        String res=Integer.toBinaryString(m);

        int count=0;

        for(int i=0;i<res.length();i++)
        {
            if(res.charAt(i)=='1')
            {
                count++;
            }
        }

        return count;

        
    }
}
public class Leetcode3750 {
    
}
