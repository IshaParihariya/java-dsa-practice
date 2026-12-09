
package dynamicProgramming;

//TLE FOR THIS OLUTION ON LEETCODE
class Solution 
{
    //REMEMBER THE RULE IN JAVA AFTER U CALLED A FUNSTION THE VALUE GIVEN WILL STILL NOT BE UODATED
    /*
    EX: INT X=0;
    FUN(0) //WHICH UPDATES X VALUE IN THE FN
    //BUT IT WILL NOT BE UPDATED IN THE CURRENT WAYS
    //STILL X=0

    //BUT FOR ARRAY OR OTHER OTHERS THIS IS NOT TRUE
    Primitive variables → copied value.
Objects/arrays → copied reference, but the same underlying object can be modified.
Java is always pass-by-value.

/*
JAVA IS ALWAYS PASS-BY-VALUE.

1. PRIMITIVE VARIABLES (int, char, boolean, etc.)
   - A copy of the value is passed to the function.
   - Changes made inside the function do NOT affect
     the original variable.

2. ARRAYS / OBJECTS
   - A copy of the reference is passed.
   - Both references point to the SAME object.
   - Changes to the object's contents are visible
     outside the function.

IMPORTANT:
Java is ALWAYS pass-by-value.
Even object references are passed by value.
*/
    int result=0;

    public void fun(int stair,int n,int count)
    {
        //there are two ways

        if(count>n)
        {
            return; //in this case as well no futher recursion
        }

        if(count==n)
        {
            result++;//increment in result

            return;
            //but if we dont return from here and go further we will be stuck in a forever loop so..
        }

        //but here is a case even if from 1 function call count==n we still have an another way so
        //that can be missed here

        fun(1,n,count+1);

        //for 2 stairs we need to make increment by 2 
    
        fun(2,n,count+2);
    }

    public int climbStairs(int n) 
    {
       
        //lets try with recursion first

        //starting from 0th stair

        //we can choose either 1 or 2 in each way
        //and at max we can go till n

        //as we startig from 0th stair
        fun(0,n,0); //initially count would be 0 fs bro

        return result;
    }
}
//another approach
class Solution1
{
    int count=0;
    public int fun(int stair,int[] arr)
    {
        //this is same as fibonacci series problem bro
        if(stair==0)
        {
            count=count+1;
            if(arr[stair]!=-1)
            {
            arr[stair]=count;
            }
            return count;//stop right there
        }

        if(stair-1>=0)
        {
        fun(stair-1,arr);
        }

        if(stair-2>=0)
        {
        fun(stair-2,arr);
        } //being precautious

        return count;
    }
   
    public int climbStairs(int n) 
    {
        //we will start from n and will to like n-1 and n-2
        int[] arr=new int[n+1];

        for(int i=0;i<=n;i++)
        {
            arr[i]=-1;
        } 

        int result=fun(n,arr);

        return result;
    }
}
//optimised one using memorisation
class Solution2
{
    int count=0;
    public int fun(int stair,int[] arr)
    {

        //this is same as fibonacci series problem bro
        if(stair==1)
        {
            return 1; //we stoping at 1th stair cuz furtheronly 1 way i.e., 0th stair
        }
        if(stair==0)
        {
            return 1;
        }
        if(stair<0)
        {
            return 0;
        }
        if(arr[stair]!=-1)
        {
            return arr[stair];
        }


        arr[stair]=fun(stair-1,arr)+fun(stair-2,arr);
        

        return arr[stair];
    }
   
    public int climbStairs(int n) 
    {
        //we will start from n and will to like n-1 and n-2
        int[] arr=new int[n+1];

        for(int i=0;i<=n;i++)
        {
            arr[i]=-1;
        } 

        int result=fun(n,arr);

        return result;
    }
}
public class Leetcode70 {
    
}
