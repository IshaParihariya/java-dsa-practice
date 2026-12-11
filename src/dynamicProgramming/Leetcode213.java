
package dynamicProgramming;

class Solution 
{
    public int fun(int index, int[] nums,int[] arr)
    {
        //if we pick end index we cant pick 0th index elem
        //we can take a boolean array
        //and put true to end index and pass it if we oicking the end index and and can use in future 
        //that if index==0 and boolean[end index]==true
        //then return 0 as we are not taking 0th one here in this case 
        //else nuums[index]
        //or we can simply divide into two parts
        //and remove first elem from one
        //and last one form other one

        if(index==0)
        {
            return nums[index];
        }

        if(index<0)
        {
            return 0;
        }

        if(arr[index]!=-1)
        {
            return arr[index];
        }

        int pick=nums[index]+fun(index-2,nums,arr);

        int notPick=0+fun(index-1,nums,arr);

        arr[index]=Math.max(pick,notPick);

        return arr[index];
        
    }

    public int fun1(int index, int[] nums,int[] arr)
    {
        if(index==1)
        {
            return nums[index];
        }

        if(index<1)
        {
            return 0;
        }

        if(arr[index]!=-1)
        {
            return arr[index];
        }

        int pick=nums[index]+fun1(index-2,nums,arr);

        int notPick=0+fun1(index-1,nums,arr);

        arr[index]=Math.max(pick,notPick);

        return arr[index];
        
    }

    public int rob(int[] nums) 
    {

        if(nums.length==1)
        {
            return nums[0]; //this case
        }
        
        int n=nums.length-1;

        int[] arr=new int[n+1];

        for(int i=0;i<arr.length;i++)
        {
            arr[i]=-1;
        }

        int res=fun1(n,nums,arr);  //removing first one

        for(int i=0;i<arr.length;i++)
        {
            arr[i]=-1;
        }

        int res1=fun(n-1,nums,arr); //removing last one

        return Math.max(res1,res);     
    }
}
public class Leetcode213 {
    
}
