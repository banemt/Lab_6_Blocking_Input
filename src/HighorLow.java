import java.util.Scanner;
import java.util.Random;
public class HighorLow {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random rand = new Random();

        int randomNumber = rand.nextInt(10) + 1;
        int guess = 0;
        boolean done = false;

        do {
            System.out.print("Enter a number between [1-10]: ");
            if (in.hasNextInt()) {
                guess = in.nextInt();
                if (guess < 1 || guess > 10) {
                    System.out.println("Invalid input. Please enter a number between [1-10]");
                }
            } else {
                System.out.println("Invalid input. Please enter a number between [1-10].");
                in.next(); // clears the buffer
            }
        } while (guess < 1 || guess > 10);

        System.out.println("The random number was: " + randomNumber);

        if (guess == randomNumber) {
            System.out.println("On the money!");
        } else if (guess > randomNumber) {
            System.out.println("The guess was too high!");
        } else {
            System.out.println("The guess was too low!");
        }
        in.close();
    }
}
