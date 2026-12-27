public interface Game {
  void startGame();

  String welcomeMessage();

  String difficultyPrompt();

  void chooseDifficulty();

  String guessPrompt();

  int takeInput();

  int compare();

  String getHint();

  boolean isGameOver();

  String playAgainPrompt();

  boolean playAgain();
}
