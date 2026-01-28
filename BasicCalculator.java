import java.util.Scanner;
public class BasicCalculator
{
    public static double add(double a,double b)
    {
        return a+b;
    }
    public static double sub(double a,double b)
    {
        return a-b;
    }
    public static double mul(double a,double b)
    {
        return a*b;
    }
    public static double div(double a,double b)
    {
        if(b==0)
        {
            System.out.println("Error:Division by Zero is not allowed for the condition");
            return 0;
        }
        return a/b;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter first number : ");
        double num1=sc.nextDouble();
        System.out.print("Enter second number : ");
        double num2=sc.nextDouble();
        System.out.print("Enter the Operation to be Performed(+,-,*,/) : ");
        char opr=sc.next().charAt(0);
        double result;
        switch(opr)
        {
            case '+':
                result=add(num1,num2);
                System.out.println("Result : " +result);
                break;
            case '-':
                result=sub(num1,num2);
                System.out.println("Result : " +result);
                break;
            case '*':
                result=mul(num1,num2);
                System.out.println("Result : " +result);
                break;
            case '/':
                result=div(num1,num2);
                System.out.println("Result : " +result);
                break;
            default:
                System.out.println("Invalid Operator.Please,Enter Valid Operator!");

        }
    }
}