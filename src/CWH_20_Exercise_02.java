import java.util.Random;
import java.util.Scanner;

public class CWH_20_Exercise_02 {
    public static void main(String[] args) {
        //  0 -> rock, 1 -> paper, 2 -> scissors
        int tries = 0;
        int userWins = 0;
        int botWins = 0;

        Random bot = new Random();
        Scanner sc = new Scanner(System.in);

        while (tries < 5) {
            //  For the computer
            int botDescision = bot.nextInt(3);

            //  Input from user
            System.out.println("Enter 0 for rock, 1 for paper & 2 for scissors: ");
            int userDecision = sc.nextInt();

            boolean win = (userDecision == 1 && botDescision == 0)
                    || (userDecision == 0 && botDescision == 2)
                    || (userDecision == 2 && botDescision == 1);

            boolean tie = userDecision == botDescision;

            if (tie) {

            } else if (win) {
                userWins++;
            } else {
                botWins++;
            }

            tries++;
        }

        if (userWins > botWins) {
            System.out.printf("You won the game by %d points!", userWins - botWins);
        } else if (botWins > userWins) {
            System.out.printf("You lost the game by %d points!", botWins - userWins);
        }
    }
}
