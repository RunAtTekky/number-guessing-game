public interface Game {
  void startGame();

  String welcomeMessage();

  void chooseDifficulty();

  int takeInput();

  int compare();

  boolean isGameOver();

  boolean playAgain();
}
