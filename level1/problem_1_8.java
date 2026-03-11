import java.util.Scanner;

public class problem_1_8 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int counter;

        System.out.print("Enter countdown number: ");
        counter = input.nextInt();

        while (counter >= 1) {
            System.out.println(counter);
            counter--;
        }

        input.close();
    }
}