package RockPaperScissors;

import java.util.*;

enum Result {
    WIN, LOSE, DRAW
}

interface Strategy {
    GameResult playRound(String userChoice);
}

@SuppressWarnings("all")
class RandomChoice implements Strategy {
    private final Random random = new Random();
    private final String[] options = {"rock", "paper", "scissors"};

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
        if ((user.equals("rock") && comp.equals("scissors")) ||
                (user.equals("scissors") && comp.equals("paper")) ||
                (user.equals("paper") && comp.equals("rock"))) {
            return Result.WIN;
        }
        return Result.LOSE;
    }
}

@SuppressWarnings("all")
public class RockPaperScissors {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        String userChoice = scanner.nextLine().trim();

        RockPaperScissorsGame game = new RockPaperScissorsGame(new RandomChoice());
        game.play(userChoice);

        scanner.close();
    }
}