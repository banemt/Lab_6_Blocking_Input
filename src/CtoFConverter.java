import java.util.Scanner;
public class CtoFConverter {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        double celsius = 0;
        double fahrenheit = 0;
        boolean done = false;
        String trash = "";

        do {
            System.out.println("Enter the temperature in Celsius [0-100]: ");
            if (in.hasNextDouble()) {
                celsius = in.nextDouble();
                in.nextLine(); // clears the buffer

                if (celsius >= 0 && celsius <= 100) {
                    fahrenheit = (celsius * 1.8) + 32;
                    System.out.println("The temperature in Fahrenheit is " + fahrenheit);

                    if (celsius == 0) {
                        System.out.println("This temperature is the freezing point of water.");
                    }
                    else if (celsius == 100) {
                        System.out.println("This temperature is the boiling point of water.");
                    }
                    done = true;
                }
            } else {
                trash = in.nextLine();
                System.out.println("Invalid input. Please input a value of Celsius [0-100] not: " + trash);
            }
        } while (!done);
    }
}
