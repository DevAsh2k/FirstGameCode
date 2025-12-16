import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        Random rand = new Random();
        
        int a = rand.nextInt(10) + 1;
        int at = 0;

        while (true) {
            System.out.print("\nGuess the number (1-10): ");
            int b = s.nextInt();
            
            if(b < 1 || b > 10){
                System.out.println("Enter a number between 1 and 10!");
                continue;
            }

            at++; 

            if (b < a){
                System.out.println("Too low!");
            } else if (b > a){
                System.out.println("Too High!");
            } else {
                System.out.println("You Win! You guessed the correct number in " + at + " Attempts!");
                break;
            }
            
            if(at == 5){
                System.out.println("Game Over! The number was " + a);
                break;
            }
        }
        s.close();     
    }
}



