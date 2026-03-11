import java.util.Scanner;

public class PowerWhile {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int number, power;
        System.out.print("Enter number and power: ");
        number = input.nextInt();
        power = input.nextInt();

        int result = 1;
        int counter = 0;

        if (power >= 0) {
            while (counter < power) {
                result *= number;
                counter++;
            }
            System.out.println("Result is " + result);
        } else {
            System.out.println("Power should be non-negative");
        }

        input.close();
    }
}