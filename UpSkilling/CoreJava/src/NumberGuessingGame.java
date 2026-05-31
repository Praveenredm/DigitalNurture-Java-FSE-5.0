import java.util.Random;

import java.util.Scanner;
public class NumberGuessingGame {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int target = rand.nextInt(100)+1;
        int guess =0;

        System.out.println("Guess a number between 1- 100");

        while(guess!= target){
            System.out.println("Enter your guess");
            guess = sc.nextInt();

            if(guess >target){
                System.out.println("Too High! Try Again");
            }
            else if(guess <target){
                System.out.println("Too Low! Try Again");
            }
            else{
                System.out.println("Correct you gueesed");
            }

        }
        sc.close();
    }
}
