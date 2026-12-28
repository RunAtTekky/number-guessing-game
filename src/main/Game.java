public interface Game {
  void startGame();

  Result compare(int input);

  int getCurrentChances();

  int getTotalChances();

  boolean isGameOver();
}
