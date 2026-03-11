import java.util.Scanner;

public class problem_1_13 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int n;

        System.out.print("Enter a natural number: ");
        n = input.nextInt();

        if (n > 0) {

            int sumFor = 0;

            for (int i = 1; i <= n; i++) {
                sumFor += i;
            }

            int sumFormula = n * (n + 1) / 2;

            System.out.println("Sum using for loop: " + sumFor);
            System.out.println("Sum using formula: " + sumFormula);
            System.out.println("Both results are equal? " + (sumFor == sumFormula));

        } else {
            System.out.println("Not a natural number");
        }

        input.close();
    }
}