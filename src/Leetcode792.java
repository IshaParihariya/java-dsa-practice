
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution 
{
    public int numMatchingSubseq(String s, String[] words) 
    {
        //now we will be storing each character with their indeces
        //when same character then indeces are overwritten 
        //so we are taking a list here
// a -> [0, 2]
// b -> [1]
// c -> [3]
// d -> [4]
// e -> [5]

        Map<Character,List<Integer>> map=new HashMap<>();

        int count=0;

        for(int i=0;i<s.length();i++)
        {
            //new thing i learnt 

            //if this caracter isnt resnt in the map then add character and a new list
            //else dont 
            map.putIfAbsent(s.charAt(i),new ArrayList<>());

            //now in that list add the new index here
            map.get(s.charAt(i)).add(i);
        }

        outer:
        for(String word:words)
        {

            boolean makeIncrement=true;

            int prev=-1; //previous index here

            //iterating through each word from words string array
            for(int i=0;i<word.length();i++)
            {
                boolean found=false; //flag

                Character ch=word.charAt(i); //current character

                if(!map.containsKey(ch))
                {
                    //to mamla hi khtm kyuki h hi nahi
                    //break the loop and get to next word from words array

                    makeIncrement=false; //mark here as well
                    found=false;
                    break; 
                }
                //now it is present then lets get to the index 
                //now if contains and the index is > than prev one then its gud else we need to break the loop here

                //this is a list here
                List<Integer> list=map.get(ch);

                int ans=-1;

                //now iterate through the index loop here
                //TLE AS ITERATING OVER AND OVER CAN BE EXPENSIVE
                //SO LETS TRY BINARY SEARCH HERE

                // for(Integer index:list)
                // {
                //     if(index>prev)
                //     {
                //         //means yes continue
                //         //we found the charcetr and at the correct position
                //         found=true;

                //         prev=index;
                //         //and now break the loop
                //         //as we found out its working well
                //         //then continue for the next character 
                //         break;
                //     }
                // }

                //BINARY SEARCH HERE
                //need to find just greater than prev 
                int start=0;
                int end=list.size()-1;
                int mid = start + (end - start) / 2;

                while(start<=end)
                {
                    mid = start + (end - start) / 2;

                    if(list.get(mid)>prev)
                    {
                        //then search in the left
                        //stire this one rn 
                        //and further if smaller found but greater than prev.. 
                        ans=list.get(mid);
                        end=mid-1;

                    }
                    else
                    {
                        start=mid+1;
                        //searching in the right
                    }



                }

                if(ans==-1)
                {
                    //then we didnt find it there hence 
                    found=false;
                    makeIncrement=false;
                    break;
                }
                prev=ans;
            }

            //need to make increment in the count of the words here
            if(makeIncrement)
            count++;
        }

        return count;

    }
}
        //order needs to be same 
        //abcde -> subaequence : ace
        //aec cannot be a subsequence
        //A subsequence is a sequence that can be obtained by deleting zero or more elements from the original sequence WITHOUT changing the relative order of the remaining elements

        //TLE

        // int count=0;

        // for(String word:words)
        // {
        //     int i=0;

        //     for(int j=0;j<s.length() && i<word.length();j++)
        //     {
        //         if(s.charAt(j)==word.charAt(i))
        //         {
        //             //gud continue
        //             i++;
        //         }
        //     }

        //     if(i==word.length())
        //     {
        //         count++;//increment in count
        //     }
        // }

        // return count;
//     }
// }
public class Leetcode792 
{
    
}
