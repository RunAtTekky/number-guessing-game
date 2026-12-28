public interface Game {
  void startGame();

  void setDifficulty(Difficulty difficulty);

  Result compare(int input);

  int getCurrentChances();

  int getTotalChances();

  boolean isGameOver();

  boolean hasWon();
}
