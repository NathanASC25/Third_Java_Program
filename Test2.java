import java.util.Random;
import java.util.Scanner;
public class Test2{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        Random random = new Random();
	int numTries = 3;
	int guess;
        System.out.printf("\nI'm thinking of a number between 1 and 100\n(including both). Can you guess what it is?\n");
        int computerNum = random.nextInt(101) + 1;
	while (numTries > 0){
	    System.out.print("\nType a number: ");
	    guess = scan.nextInt();
            if (guess == computerNum){
                System.out.printf("\nYou guessed right with %d attempt(s) left! The number is: %d\n", numTries, computerNum);
		break;
	    }
	    else{
                if (guess > computerNum){
	            System.out.printf("\nYour guess (%d) is too high. You have %d tries left.\n", guess, numTries - 1);
		}
		else{
		    System.out.printf("\nYour guess (%d) is too low. You have %d tries left.\n", guess, numTries - 1);
	        }
	    }
	    numTries--;
	}
        System.out.printf("\nYou have no tries left! The answer is: %d\n", computerNum);
    }
}
