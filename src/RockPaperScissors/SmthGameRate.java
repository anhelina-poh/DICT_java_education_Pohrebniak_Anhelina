package RockPaperScissors;

@SuppressWarnings("all")
public class SmthGameRate {
    private final Strategy strategy;
    private final String player;
    private int playerScore;

    public SmthGameRate(Strategy strategy, Rating ratingManager, String playerName) {
        this.strategy = strategy;
        this.player = playerName;
        this.playerScore = ratingManager.getScore(playerName);
    }

    public void playRound(String userChoice) {
        GameResult result = strategy.playRound(userChoice);
        showResult(result);
        updateScore(result.getResult());
    }

    private void showResult(GameResult result) {
        String compChoice = result.getComputerChoice();
        switch (result.getResult()) {
            case LOSE -> System.out.println("Sorry, but the computer chose " + compChoice);
            case DRAW -> System.out.println("There is a draw (" + compChoice + ")");
            case WIN -> System.out.println("Well done. The computer chose " + compChoice + " and failed");
        }
    }

    private void updateScore(Result result) {
        switch (result) {
            case DRAW -> playerScore += 50;
            case WIN -> playerScore += 100;
            case LOSE -> {
            }
        }
    }

    public void showScore() {
        System.out.println("Your rating: " + playerScore);
    }

    public String getPlayer() {
        return player;
    }
}