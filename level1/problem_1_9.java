import java.util.Scanner;

public class problem_1_9 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int counter;

        System.out.print("Enter countdown number: ");
        counter = input.nextInt();

        for (int i = counter; i >= 1; i--) {
            System.out.println(i);
        }

        input.close();
    }
}