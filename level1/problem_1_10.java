import java.util.Scanner;

public class problem_1_10 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        double total = 0.0;
        double number;

        System.out.print("Enter number (0 to stop): ");
        number = input.nextDouble();

        while (number != 0) {
            total += number;
            System.out.print("Enter number (0 to stop): ");
            number = input.nextDouble();
        }

        System.out.println("Total sum is " + total);

        input.close();
    }
}