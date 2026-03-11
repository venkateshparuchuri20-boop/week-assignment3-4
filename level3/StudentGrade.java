import java.util.Scanner;

public class StudentGrade {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double physics, chemistry, maths;

        System.out.print("Enter marks in Physics, Chemistry and Maths: ");
        physics = input.nextDouble();
        chemistry = input.nextDouble();
        maths = input.nextDouble();

        double average = (physics + chemistry + maths) / 3;

        String grade;
        String remarks;

        if (average >= 90) {
            grade = "A";
            remarks = "Excellent";
        } 
        else if (average >= 75) {
            grade = "B";
            remarks = "Very Good";
        } 
        else if (average >= 60) {
            grade = "C";
            remarks = "Good";
        } 
        else if (average >= 40) {
            grade = "D";
            remarks = "Pass";
        } 
        else {
            grade = "F";
            remarks = "Fail";
        }

        System.out.println("Average Mark: " + average);
        System.out.println("Grade: " + grade);
        System.out.println("Remarks: " + remarks);

        input.close();
    }
}