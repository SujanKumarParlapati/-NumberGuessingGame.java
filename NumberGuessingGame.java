import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        int numberToGuess = random.nextInt(100) + 1;
        int attempts = 0;
        int maxAttempts = 6;
        boolean Won = false;
        
        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("I'm thinking of a number between 1 and 100.");
        System.out.println("You have " + maxAttempts + " attempts to guess it!");
        System.out.println();
        
        while (attempts < maxAttempts && !Won) {
            System.out.print("Enter your guess (Attempt " + (attempts + 1) + "/" + maxAttempts + "): ");
            
            try {
                int guess = scanner.nextInt();
                attempts++;
                
                if (guess == numberToGuess) {
                    Won = true;
                    System.out.println(" Congratulations! You guessed it right!");
                    System.out.println("The number was " + numberToGuess);
                    System.out.println("You won in " + attempts + " attempts!");
                } else if (guess < numberToGuess) {
                    System.out.println("Too low! Try a higher number.");
                } else {
                    System.out.println("Too high! Try a lower number.");
                }
                
                if (Won && attempts < maxAttempts) {
                    System.out.println("Attempts remaining: " + (maxAttempts - attempts));
                    System.out.println();
                }
                
            } catch (Exception e) {
                System.out.println("Please enter a valid number!");
                scanner.nextLine(); 
            }
        }
        
        if (Won) {
            System.out.println(" Game Over! You've used all your attempts.");
            System.out.println("The number was: " + numberToGuess);
        }
        
        System.out.println("Thanks for playing!");
        scanner.close();
    }
}