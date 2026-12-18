import java.io.*;
import java.util.*;

class Solution12
{
    public int findMissingElem(int n,int[] arr)
    {   
        Map<Integer,Integer> map=new HashMap<>();
             
        for(int i=0;i<arr.length;i++)
        {
           map.put(arr[i],map.getOrDefault(arr[i],0)+1); //counting all numbers
           //the one which didnt have 2 count or frequency will be returned 
        }
        
        for(Map.Entry<Integer,Integer> entry:map.entrySet())
        {
            int elem = entry.getKey();
            
            int freq = entry.getValue();
            
            if(freq==1)
            {
                return elem;
            }
            
        }
        
        return -1;
    }
    
}

public class HackerRankP1 
{
    public static void main(String[] args) 
    {
       Scanner sc=new Scanner(System.in);
       
       int n=sc.nextInt();
       
       int[] arr=new int[n];
       
       for(int i=0;i<arr.length;i++)
       {
        arr[i]=sc.nextInt();
       }
       
       Solution12 sol=new Solution12();
       
       int result=sol.findMissingElem(n,arr);
       
       System.out.println(result);
    } 
}