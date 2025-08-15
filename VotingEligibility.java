import java.util.Scanner;

public class VotingEligibility {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask the user for their age
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        // Check eligibility
        if (age >= 18) {
            System.out.println("You are eligible to vote in Kenya!");
        } else {
            System.out.println("You are NOT eligible to vote. You must be at least 18 years old.");
        }

        scanner.close();
    }
}
