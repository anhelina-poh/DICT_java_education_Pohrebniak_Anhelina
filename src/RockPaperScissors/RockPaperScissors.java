package RockPaperScissors;

import java.util.Scanner;

enum Result {
    WIN, LOSE, DRAW
}

interface Strategy {
    GameResult playRound(String userChoice);
}

@SuppressWarnings("all")
class UnbeatableStrategy implements Strategy {
    @Override
    public GameResult playRound(String userChoice) {
        String compChoice = switch (userChoice) {
            case "rock" -> "paper";
            case "paper" -> "scissors";
            default -> "rock";
        };
        return new GameResult(compChoice, Result.LOSE);
    }
}

@SuppressWarnings("all")
public class RockPaperScissors {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        String userChoice = scanner.nextLine().trim();

        RockPaperScissorsGame game = new RockPaperScissorsGame(new UnbeatableStrategy());
        game.play(userChoice);

        scanner.close();
    }
}
