import java.util.Scanner;
public class FactorialRecursion
{
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Number : ");
        int num=sc.nextInt();
        if(num<0)
        {
            System.out.println("Factorial is not defined for Negative Numbers!");
        }
        else
        {
            System.out.println("Factorial of " + num + " is : " +factorial(num));
        }
    }
    public static int factorial(int n)
    {
        if(n==0)
        {
            return 0;
        }
        else
        {
            int f=1;
            for(int i=1;i<=n;i++)
            {
                f=f*i;
            }
            return f;

        }
    }
}