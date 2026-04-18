import java.util.Scanner;

public class VotingEligibility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Scanner object banaya

        // Input
        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        // Conditional statements
        if (age >= 18) {
            System.out.println("You are eligible");
        } else {
            System.out.println("You are NOT eligible");
        }
    }
}