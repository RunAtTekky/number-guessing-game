public interface GameView {
  String welcomeMessage();

  String chooseDifficultyPrompt();

  void chooseDifficultyInput();

  void startGame();

  String guessPrompt();

  Result guessInput();

  String guessResultMessage(Result result);

  boolean isGameOver();

  String playAgainPrompt();

  boolean playAgainInput();
}
