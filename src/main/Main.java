void main() {
  Game game = new GameImpl();
  gameLoop(game);

}

void gameLoop(Game game) {
  System.out.println(game.welcomeMessage());
  System.out.println(game.difficultyPrompt());
  game.chooseDifficulty();

  game.startGame();

  while (!game.isGameOver()) {
    System.out.println(game.guessPrompt());
    game.guessInput();

    System.out.println(game.getHint());
  }

  System.out.println(game.playAgainPrompt());
  if (game.playAgain()) {
    gameLoop(game);
  }
}
