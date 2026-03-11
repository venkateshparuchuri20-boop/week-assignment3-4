import java.util.Scanner;

public class FactorsWhile {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int number;

        System.out.print("Enter a positive number: ");
        number = input.nextInt();

        int counter = 1;

        if (number > 0) {
            while (counter < number) {
                if (number % counter == 0)
                    System.out.println(counter);
                counter++;
            }
        } else {
            System.out.println("Not a positive integer");
        }

        input.close();
    }
}