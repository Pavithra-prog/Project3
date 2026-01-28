import java.util.Random;
import java.util.Scanner;
public class NumberGuessingGame
{
    public static void main(String[] args)
    {
        Random random=new Random();
        Scanner sc=new Scanner(System.in);
        int rnum=random.nextInt(100)+1;
        int maxattempts=5;
        int attempts=0;
        int guess=0;
        System.out.println("Welcome to Number Guessing Game!");
        System.out.println("Guess a Number between 1 and 100");
        System.out.print("You have " + maxattempts + " attempts.\n");
        while(attempts<maxattempts)
        {
            System.out.println("Enter your guess : ");
            if(!sc.hasNextInt())
            {
                System.out.println("Invalid Input!.Please enter a number");
                sc.next();
                continue;
            }
            guess=sc.nextInt();
            attempts++;
            if(guess>rnum)
            {
                System.out.println("Too High");
            }
            else if(guess<rnum)
            {
                System.out.println("Too Low");
            }
            else
            {
                System.out.println("Congratulations! You guessed the number in " + attempts + "attempts");
                break;
            }
            System.out.println("Attempts left : " +(maxattempts-attempts));

        }
        if(guess!=rnum)
        {
            System.out.println("Game Over!The correct number was " +rnum);
        }
    }
}
