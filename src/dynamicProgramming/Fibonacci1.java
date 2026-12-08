
package dynamicProgramming;

//Recursion
class Fibo
{
    public int fibo(int n)
    {
        if(n<=1)
            return n;
        else
        {
            return fibo(n-2)+fibo(n-1); //recursion
        }
    }
}

//using dynamic programing -> Tabulation
class Fibo2
{
    public int fibo(int n)
    {
        if(n <= 1)
            return n;
        
        int[] arr=new int[n+1];
        
        arr[0]=0;
        arr[1]=1;
        
        for(int i=2;i<=n;i++)
        {
            arr[i]=arr[i-2]+arr[i-1];
        }
        
        return arr[n];
    }
}
//dp -> memorisation
class Fibo3
{
    
    public void arrInitialisation(int[] arr)
    {
         for(int i=0;i<arr.length;i++)
        {
            arr[i]=-1;
        }
    }
    public int fibo(int n,int[] arr)
    {
        

        
        if(n<=1)
        {
            arr[n]=n;
            
            return arr[n];
        }
        
        //else
         arr[n]=fibo(n-2,arr)+fibo(n-1,arr);
         
        return arr[n];
        }
    
}
public class Fibonacci1 
{
    public static void main(String[] args)
    {
        
        
        
        Fibo3 fibo=new Fibo3();
        
        
        int n=3;
        
        int[] arr=new int[n+1];
        
        fibo.arrInitialisation(arr);
        
        
        int res=fibo.fibo(n, arr);
        
        System.out.println(res);
//        Fibo f=new Fibo();
//        
////        int result=f.fibo(5);
////        
////        System.out.println(result);
//
////for printing the whole fibonacci serious
//int n=5;
//for(int i=0;i<n;i++)
//{
//    System.out.print(f.fibo(i)+" ");
//}
    }
}
