
package dynamicProgramming;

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

//using dynamic programing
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
public class Fibonacci1 
{
    public static void main(String[] args)
    {
        Fibo f=new Fibo();
        
//        int result=f.fibo(5);
//        
//        System.out.println(result);

//for printing the whole fibonacci serious
int n=5;
for(int i=0;i<n;i++)
{
    System.out.print(f.fibo(i)+" ");
}
    }
}
