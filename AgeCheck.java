package Practice;
import java.util.Scanner;

public class AgeCheck {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter your age: ");
            int age = sc.nextInt();
            if (age < 0 || age > 100) {
                throw new InvalidAgeException("Age must be between 0 and 100!");
            }
            System.out.println("Valid Age: " + age);
        } catch (InvalidAgeException e) {
            System.out.println("Custom Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Invalid Input! Please enter a number.");
        }
    }
}