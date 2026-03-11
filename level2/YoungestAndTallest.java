import java.util.Scanner;

public class YoungestAndTallest {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int ageAmar, ageAkbar, ageAnthony;
        double heightAmar, heightAkbar, heightAnthony;

        System.out.print("Enter ages of Amar, Akbar, Anthony: ");
        ageAmar = input.nextInt();
        ageAkbar = input.nextInt();
        ageAnthony = input.nextInt();

        System.out.print("Enter heights of Amar, Akbar, Anthony: ");
        heightAmar = input.nextDouble();
        heightAkbar = input.nextDouble();
        heightAnthony = input.nextDouble();

        if (ageAmar < ageAkbar && ageAmar < ageAnthony)
            System.out.println("Amar is youngest");
        else if (ageAkbar < ageAmar && ageAkbar < ageAnthony)
            System.out.println("Akbar is youngest");
        else
            System.out.println("Anthony is youngest");

        if (heightAmar > heightAkbar && heightAmar > heightAnthony)
            System.out.println("Amar is tallest");
        else if (heightAkbar > heightAmar && heightAkbar > heightAnthony)
            System.out.println("Akbar is tallest");
        else
            System.out.println("Anthony is tallest");

        input.close();
    }
}