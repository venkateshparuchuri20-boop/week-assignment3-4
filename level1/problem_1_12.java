import java.util.Scanner;

public class problem_1_12 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int n;

        System.out.print("Enter a natural number: ");
        n = input.nextInt();

        if (n > 0) {

            int sumWhile = 0;
            int i = 1;

            while (i <= n) {
                sumWhile += i;
                i++;
            }

            int sumFormula = n * (n + 1) / 2;

            System.out.println("Sum using while loop: " + sumWhile);
            System.out.println("Sum using formula: " + sumFormula);
            System.out.println("Both results are equal? " + (sumWhile == sumFormula));

        } else {
            System.out.println("Not a natural number");
        }

        input.close();
    }
}