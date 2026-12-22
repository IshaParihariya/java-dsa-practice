  
 import java.util.* ;
import java.io.*;
public class CodingNinjaSubsetSumToK {
  



    public static boolean fun(int index,int k,int[] arr,Boolean[][] vis)
    {
        if(k==0)
        {
            return true;
        }

        if(k<0)
        {
            return false;
        }
        
        if(index>=arr.length)
        {
            //not valid case
            return false;
        }

        if(vis[index][k]!=null)
        {
            return vis[index][k];
        }


        boolean notChoosing=fun(index+1,k,arr,vis); //not choosing so no changes in target value

        boolean choosing=fun(index+1,k-arr[index],arr,vis); //choosing so changes in target value 

        vis[index][k]= (notChoosing||choosing);

        return vis[index][k];
    }
    public static boolean subsetSumToK(int n, int k, int arr[])
    {
        if(n==1)
        {
            if(arr[0]==k)
            {
            return true;
            }
            return false;
        }

        Boolean[][] vis = new Boolean[n][k + 1];

        

        //starting from index 0 onwards
        boolean res= fun(0,k,arr,vis);

        return res;
    }
}

    

