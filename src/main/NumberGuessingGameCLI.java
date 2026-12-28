void main() {
  GameView gameView = new GameViewImpl();
  gameLoop(gameView);
}

void gameLoop(GameView gameView) {
  System.out.println(gameView.welcomeMessage());
  System.out.println(gameView.chooseDifficultyPrompt());
  gameView.chooseDifficultyInput();

  gameView.startGame();

  do {
    System.out.println(gameView.guessPrompt());
    var res = gameView.guessInput();

    System.out.println(gameView.guessResultMessage(res));
  } while (!gameView.isGameOver());

  System.out.println(gameView.gameOverResultMessage());

  System.out.println(gameView.playAgainPrompt());
  if (gameView.playAgainInput()) {
    gameLoop(gameView);
  }
}
