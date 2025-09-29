import java.util.Scanner;

public class FuelCosts {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        double tankGallons = 0;
        double milesPerGallons = 0;
        double pricePerGallon = 0;
        double costPer100Miles = 0;
        double distanceOnTank = 0;

        do {
            System.out.print("Enter vehicle's fuel tank capacity in gallons: ");
            if (in.hasNextDouble()) {
                tankGallons = in.nextDouble();
                if (tankGallons > 0) {
                    break;
                } else {
                    System.out.println("Invalid input, must be greater than 0");
                }
            } else {
                System.out.println("Invalid input, please enter a number");
                in.nextLine(); // clear the buffer
            }
        } while (true);

        do {
            System.out.print("Enter vehicle's miles per gallon: ");
            if (in.hasNextDouble()) {
                milesPerGallons = in.nextDouble();
                if (milesPerGallons > 0) {
                    break;
                } else {
                    System.out.println("Invalid input, must be greater than 0");
                }
            } else {
                System.out.println("Invalid input, please enter a number");
                in.nextLine(); //clear the buffer
            }
        } while (true);

        do {
            System.out.print("Enter fuel price per gallon: ");
            if (in.hasNextDouble()) {
                pricePerGallon = in.nextDouble();
                if (pricePerGallon > 0) {
                    break;
                } else {
                    System.out.println("Invalid input, must be greater than 0");
                }
            } else {
                System.out.println("Invalid input, please enter a number");
                in.nextLine(); //clear the buffer
            }
        } while (true);

        costPer100Miles = (100 / milesPerGallons) * pricePerGallon;
        distanceOnTank = milesPerGallons * tankGallons;

        System.out.println("Cost to drive 100 miles: $" +costPer100Miles);
        System.out.println("Total distance vehicle can go on one tank of fuel: " + distanceOnTank + " miles.");

        in.close();
    }
}
