import java.util.Scanner;

public class PowerFor {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int number, power;
        System.out.print("Enter number and power: ");
        number = input.nextInt();
        power = input.nextInt();

        int result = 1;

        if (power >= 0) {
            for (int i = 1; i <= power; i++) {
                result *= number;
            }
            System.out.println("Result is " + result);
        } else {
            System.out.println("Power should be non-negative");
        }

        input.close();
    }
}