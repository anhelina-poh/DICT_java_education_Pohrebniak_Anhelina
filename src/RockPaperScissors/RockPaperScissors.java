package RockPaperScissors;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

enum Result {
    WIN, LOSE, DRAW
}

interface Strategy {
    GameResult playRound(String userChoice);
}

@SuppressWarnings("all")
class RandomChoice implements Strategy {
    private final Random random = new Random();
    private final String[] options;

    public RandomChoice(String[] options) {
        this.options = options;
    }

    @Override
    public GameResult playRound(String userChoice) {
        String compChoice = options[random.nextInt(options.length)];
        Result result = getResult(userChoice, compChoice);
        return new GameResult(compChoice, result);
    }

    private Result getResult(String user, String comp) {
        if (user.equals(comp)) {
            return Result.DRAW;
        }
        List<String> list = Arrays.asList(options);
        int userIndex = list.indexOf(user);
        int compIndex = list.indexOf(comp);
        int n = options.length;
        int diff = (compIndex - userIndex + n) % n;

        if (diff <= n / 2) {
            return Result.LOSE;
        } else {
            return Result.WIN;
        }
    }
}

@SuppressWarnings("all")
public class RockPaperScissors {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String playerName = scanner.nextLine().trim();
        System.out.println("Hello, " + playerName);

        Rating rating = new Rating("rating.txt");
        String[] defOptions = {"rock", "paper", "scissors"};
        Strategy strategy = new RandomChoice(defOptions);
        SmthGameRate game = new SmthGameRate(strategy, rating, playerName);

        while (true) {
            String userInput = scanner.nextLine().trim().toLowerCase();

            if (InputValidator.isExit(userInput)) {
                System.out.println("Bye!");
                break;
            } else if (InputValidator.isRating(userInput)) {
                game.showScore();
            } else if (InputValidator.isValidChoice(userInput, defOptions)) {
                game.playRound(userInput);
            } else {
                System.out.println("Invalid input");
            }
        }

        scanner.close();
    }
}