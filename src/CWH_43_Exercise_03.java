import java.util.Random;
import java.util.Scanner;

class Game {
    int randNum;
    int userNum;
    int noOfGuesses = 0;

    public Game() {
        Random rand = new Random();
        randNum = rand.nextInt(100);
    }

    public void takeUserInput() {
        Scanner sc = new Scanner(System.in);
        userNum = sc.nextInt();
    }

    public boolean isCorrectNumber() {
        if (userNum > randNum) {
            System.out.println("Your number is greater than the number!");
            noOfGuesses += 1;
            return false;
        } else if (userNum < randNum) {
            System.out.println("Your number is smaller than the number!");
            noOfGuesses += 1;
            return false;
        } else {
            System.out.println("You guessed the correct number!");
            noOfGuesses += 1;
            System.out.printf("Number of guesses: %d", noOfGuesses);
            return true;
        }
    }
}

public class CWH_43_Exercise_03 {
    public static void main(String[] args) {
        Game game = new Game();

        do {
            System.out.print("Enter your guess: ");
            game.takeUserInput();
        } while (!game.isCorrectNumber());
    }
}
