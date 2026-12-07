package RockPaperScissors;

@SuppressWarnings("all")
public class RockPaperScissorsGame {
    private final Strategy strategy;

    public RockPaperScissorsGame(Strategy strategy) {
        this.strategy = strategy;
    }

    public void play(String userChoice) {
        GameResult result = strategy.playRound(userChoice);
        printResult(result);
    }

    private void printResult(GameResult result) {
        String compChoice = result.getComputerChoice();
        switch (result.getResult()) {
            case LOSE -> System.out.println("Sorry, but the computer chose " + compChoice);
            case DRAW -> System.out.println("There is a draw (" + compChoice + ")");
            case WIN -> System.out.println("Well done. The computer chose " + compChoice + " and failed");
        }
    }
}