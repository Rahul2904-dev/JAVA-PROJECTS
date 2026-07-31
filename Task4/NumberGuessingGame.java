package Task4;

import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();
        int secretNumber = random.nextInt(100) + 1;
         int attempts = 0;
         while (true) {
             System.out.println("Enter your guess : ");
             int guess = input.nextInt();
             attempts++;
             if (guess == secretNumber){
                 System.out.println("Correct! you guessed it in " + attempts + " attempts");
                 break;
             } else if (guess < secretNumber) {
                 System.out.println("Too Low, Try Another");
             } else {
                 System.out.println("Too High, Try Another");
             }

         }
    }
}
