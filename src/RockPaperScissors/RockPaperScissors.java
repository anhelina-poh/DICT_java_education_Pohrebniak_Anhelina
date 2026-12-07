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
    private String[] options;

    public RandomChoice(String[] options) {
        this.options = options;
    }

    public void setOptions(String[] options) {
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

        String optionsInput = scanner.nextLine().trim();
        String[] gameOptions;
        if (optionsInput.isEmpty()) {
            gameOptions = new String[]{"rock", "paper", "scissors"};
        } else {
            gameOptions = optionsInput.split("\\s*,\\s*");
            for (int i = 0; i < gameOptions.length; i++) {
                gameOptions[i] = gameOptions[i].toLowerCase().trim();
            }
        }

        Rating rating = new Rating("rating.txt");
        RandomChoice strategy = new RandomChoice(gameOptions);
        SmthGameRate game = new SmthGameRate(strategy, rating, playerName);

        System.out.println("Okay, let's start");

        while (true) {
            String userInput = scanner.nextLine().trim().toLowerCase();

            if (InputValidator.isExit(userInput)) {
                System.out.println("Bye!");
                break;
            } else if (InputValidator.isRating(userInput)) {
                game.showScore();
            } else if (InputValidator.isValidChoice(userInput, gameOptions)) {
                game.playRound(userInput);
            } else {
                System.out.println("Invalid input");
            }
        }

        scanner.close();
    }
}