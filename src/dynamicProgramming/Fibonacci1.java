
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
