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
    return "Welcome";
  }

  @Override
  public String chooseDifficultyPrompt() {
    return "Difficulty";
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
    return "Guess";
  }

  @Override
  public Result guessInput() {
    int input = scanner.nextInt();
    return game.compare(input);
  }

  @Override
  public String guessResultMessage(Result result) {
    return "Result: " + result;
  }

  @Override
  public boolean isGameOver() {
    return game.isGameOver();
  }

  @Override
  public String playAgainPrompt() {
    return "Play again";
  }

  @Override
  public boolean playAgainInput() {
    int input = scanner.nextInt();
    return input == 1;
  }
}
