import java.util.Scanner;

public class GameCLI implements Game {
  private final GameState gameState;
  Scanner scanner;
  private int currentInput;

  GameCLI() {
    gameState = new GameState();
    scanner = new Scanner(System.in);
  }

  @Override
  public void startGame() {
    int rand = randomNumber(1, 100);
    gameState.setTargetNumber(rand);
  }

  private int randomNumber(int start, int end) {
    return (int) (start + Math.random() * (end - start));
  }

  @Override
  public String welcomeMessage() {
    return "Welcome to number guessing game";
  }

  @Override
  public String difficultyPrompt() {
    return "Difficult\n1. Easy\n2. Medium\n3. Hard";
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
    return "Enter your guess";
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
    return "Want to play again? Press 1";
  }

  @Override
  public boolean playAgain() {
    return takeInput() == 1;
  }
}
