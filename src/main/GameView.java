public interface GameView {
  String welcomeMessage();

  String chooseDifficultyPrompt();

  void chooseDifficultyInput();

  String guessPrompt();

  Result guessInput();

  String guessResultMessage();

  String playAgainPrompt();

  boolean playAgainInput();
}
