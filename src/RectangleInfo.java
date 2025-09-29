import java.util.Scanner;
public class RectangleInfo {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        double height = 0;
        double width = 0;
        double diagonal = 0;
        double area = 0;
        double perimeter = 0;
        boolean done = false;

        do {
            System.out.print("Enter the height of the rectangle: ");
            if  (in.hasNextDouble()) {
                height = in.nextDouble();
                if (height > 0) {
                    break;
                } else {
                    System.out.println("Invalid Input. Number must be greater than 0.");
                }
            } else  {
                System.out.println("Invalid Input. Input must be a number.");
                in.nextLine(); // clears the buffer
            }
            } while (true);

        do {
            System.out.print("Enter the width of the rectangle: ");
            if (in.hasNextDouble()) {
                width = in.nextDouble();
                if (width > 0) {
                    break;
                } else {
                    System.out.println("Invalid Input. Number must be greater than 0.");
                }
            } else {
                System.out.println("Invalid Input. Input must be a number.");
                in.nextLine(); // clears the buffer
            }
        } while (true);

        area = (height * width);
        System.out.println("The area of the rectangle is: " + area);

        perimeter = (height * width) + (height * width);
        System.out.println("The perimeter of the rectangle is: " + perimeter);

        diagonal = (height * height) + (width * width);
        diagonal = Math.sqrt(diagonal);
        System.out.println("The diagonal of the rectangle is: " + diagonal);
    }
}
