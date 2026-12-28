import java.util.Scanner;

public class GameViewImpl implements GameView {
  private final Game game;
  private final Scanner scanner;

  GameViewImpl() {
    game = new GameImpl();
    scanner = new Scanner(System.in);
  }

  @Override
  public String welcomeMessage() {
    return "Welcome to the Number Guessing Game!\nI'm thinking of a number between 1 and 100.\n";
  }

  @Override
  public String chooseDifficultyPrompt() {
    return "Choose Difficulty:\n1. Easy (10 chances)\n2. Medium (5 chances)\n3. Hard (3 chances)";
  }

  @Override
  public void chooseDifficultyInput() {
    int choice = scanner.nextInt();

    switch (choice) {
      case 1 -> game.setDifficulty(Difficulty.EASY);
      case 2 -> game.setDifficulty(Difficulty.MEDIUM);
      case 3 -> game.setDifficulty(Difficulty.HARD);
      default -> chooseDifficultyInput();
    }
  }

  @Override
  public void startGame() {
    game.startGame();
  }

  @Override
  public String guessPrompt() {
    return "\n" + game.getCurrentChances() + "/" + game.getTotalChances() + "\nGuess the number:";
  }

  @Override
  public Result guessInput() {
    int input = scanner.nextInt();
    return game.compare(input);
  }

  @Override
  public String guessResultMessage(Result result) {
    if (result == Result.CORRECT) {
      return "\nCORRRRRRRECT";
    }
    return "\nIncorrect! " + game.getCurrentGuess() + " is " + result + " than the target number";
  }

  @Override
  public boolean isGameOver() {
    return game.isGameOver();
  }

  @Override
  public String gameOverResultMessage() {
    return "You " + (game.hasWon() ? "WON in " + game.getCurrentChances() + " attempts" : "LOST\n") + "\nThe answer was: " + game.getTargetNumber();
  }

  @Override
  public String playAgainPrompt() {
    return "\nWant to play again?\nPress 1";
  }

  @Override
  public boolean playAgainInput() {
    int input = scanner.nextInt();
    return input == 1;
  }
}
