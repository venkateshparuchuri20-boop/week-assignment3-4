import java.util.Scanner;

public class problem_1_15 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int number;

        System.out.print("Enter a positive integer: ");
        number = input.nextInt();

        if (number > 0) {

            int factorial = 1;

            for (int i = 1; i <= number; i++) {
                factorial *= i;
            }

            System.out.println("Factorial is " + factorial);

        } else {
            System.out.println("Not a natural number");
        }

        input.close();
    }
}