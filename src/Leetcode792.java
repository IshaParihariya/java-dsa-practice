class Solution 
{
    public int numMatchingSubseq(String s, String[] words) 
    {
        //order needs to be same 
        //abcde -> subaequence : ace
        //aec cannot be a subsequence
        //A subsequence is a sequence that can be obtained by deleting zero or more elements from the original sequence WITHOUT changing the relative order of the remaining elements

        int count=0;

        for(String word:words)
        {
            int i=0;

            for(int j=0;j<s.length() && i<word.length();j++)
            {
                if(s.charAt(j)==word.charAt(i))
                {
                    //gud continue
                    i++;
                }
            }

            if(i==word.length())
            {
                count++;//increment in count
            }
        }

        return count;
    }
}
public class Leetcode792 
{
    
}
