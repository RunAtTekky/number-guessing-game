import java.util.Scanner;

public class GameCLI implements Game {
  private GameState gameState;
  Scanner scanner = new Scanner(System.in);
  private int currentInput;

  @Override
  public void startGame() {

  }

  @Override
  public String welcomeMessage() {
    return "Welcome to number guessing game";
  }

  @Override
  public String difficultyPrompt() {
    return "";
  }

  @Override
  public void chooseDifficulty() {
    int input = takeInput();

    switch (input) {
      case 1 -> gameState.setDifficulty(Difficulty.EASY);
      case 2 -> gameState.setDifficulty(Difficulty.MEDIUM);
      case 3 -> gameState.setDifficulty(Difficulty.HARD);
      default -> chooseDifficulty();
    }
  }

  @Override
  public String guessPrompt() {
    return "";
  }

  @Override
  public int takeInput() {
    currentInput = scanner.nextInt();
    return currentInput;
  }

  @Override
  public int compare() {
    return Integer.compare(currentInput, gameState.getTargetNumber());
  }

  @Override
  public String getHint() {
    int comp = compare();

    if (comp == 0) {
      return "Correct Answer";
    } else if (comp > 0) {
      return "Your input is higher";
    } else {
      return "Your input is lower";
    }
  }

  @Override
  public boolean isGameOver() {
    return compare() == 0;
  }

  @Override
  public String playAgainPrompt() {
    return "";
  }

  @Override
  public boolean playAgain() {
    return takeInput() == 1;
  }
}
