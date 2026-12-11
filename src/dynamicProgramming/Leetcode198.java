
package dynamicProgramming;

//with just recursion -> 2^n
class Solution 
{
    public int fun(int index,int[] nums)
    {
        if(index<0)
        {
            return 0; //as noting to add here 
            //as theres no negative index in the array
        }
        if(index==0)
        {
            //if we are getting 0 index means we had index 2 before this 
            //as we are onlt taking non adjacent ones
            //so if we get 0 means index earlier would have been 2 in pick
            //or 1 for not pick case 
            return nums[index];
        }
        int pick=nums[index]+fun(index-2,nums);

        int notPick=0+fun(index-1,nums);

        return Math.max(pick,notPick);
    }

    public int rob(int[] nums) 
    {
        //there will always be two cases 
        //while choosing subsequence with no adjacent elems
        //if we start from end of the array i.e., the last elem -> n
        //then we need to go n-2 as n-1 is ajacent 
        //so it will have two stuff either pick n-2 with or 
        //leave n and pick n-1 and for these also further there will be cases

        int n=nums.length-1;

        int res=fun(n,nums); //starting from end elem index

        return res;
    }
}
//using memorisation 
// TC: O(N)
// SC: O(N) + O(N) STACK SPACE
class Solution1 
{
    public int fun(int index,int[] nums,int[] arr)
    {
        if(index<0)
        {
            return 0; //as noting to add here 
            //as theres no negative index in the array
        }
        if(index==0)
        {
            //if we are getting 0 index means we had index 2 before this 
            //as we are onlt taking non adjacent ones
            //so if we get 0 means index earlier would have been 2 in pick
            //or 1 for not pick case 
            return nums[index];
        }
        if(arr[index]!=-1)
        {
            return arr[index];
        }

        
        int pick=nums[index]+fun(index-2,nums,arr);

        int notPick=0+fun(index-1,nums,arr);

        arr[index]= Math.max(pick,notPick);

        return arr[index];
    }

    public int rob(int[] nums) 
    {
        //there will always be two cases 
        //while choosing subsequence with no adjacent elems
        //if we start from end of the array i.e., the last elem -> n
        //then we need to go n-2 as n-1 is ajacent 
        //so it will have two stuff either pick n-2 with or 
        //leave n and pick n-1 and for these also further there will be cases
        int n=nums.length-1;

        int[] arr=new int[n+1];

        for(int i=0;i<arr.length;i++)
        {
            arr[i]=-1;
        }

        int res=fun(n,nums,arr); //starting from end elem index

        return res;
    }
}

public class Leetcode198 {
    
}
