public class GameImpl implements Game {
  private final GameState gameState;
  private final int START;
  private final int END;

  private int guessesMade;

  GameImpl() {
    this(1, 100);
  }

  GameImpl(int start, int end) {
    gameState = new GameState();
    this.START = start;
    this.END = end;
  }

  @Override
  public void startGame() {
    guessesMade = 0;
    gameState.setTargetNumber(randomNumber());
  }

  @Override
  public void setDifficulty(Difficulty difficulty) {
    gameState.setDifficulty(difficulty);
  }

  @Override
  public Result compare(int input) {
    if (input < gameState.getTargetNumber()) return Result.LOWER;
    else if (input > gameState.getTargetNumber()) return Result.HIGHER;
    return Result.CORRECT;
  }

  @Override
  public int getCurrentChances() {
    return guessesMade;
  }

  @Override
  public int getTotalChances() {
    return gameState.getDifficulty().numberOfChoices();
  }

  @Override
  public boolean isGameOver() {
    return getCurrentChances() >= getTotalChances();
  }

  private int randomNumber() {
    return (int) (START + Math.random() * (END - START));
  }
}
