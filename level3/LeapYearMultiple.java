import java.util.Scanner;

public class LeapYearMultiple {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int year;

        System.out.print("Enter year: ");
        year = input.nextInt();

        if (year < 1582) {
            System.out.println("Not a valid year in Gregorian calendar");
        } 
        else {
            if (year % 4 == 0) {
                if (year % 100 == 0) {
                    if (year % 400 == 0)
                        System.out.println("Year is a Leap Year");
                    else
                        System.out.println("Not a Leap Year");
                } 
                else {
                    System.out.println("Year is a Leap Year");
                }
            } 
            else {
                System.out.println("Not a Leap Year");
            }
        }

        input.close();
    }
}