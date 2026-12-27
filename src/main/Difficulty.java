public enum Difficulty {
  EASY(10),
  MEDIUM(5),
  HARD(3),
  ;

  private final int choices;

  Difficulty(int choices) {
    this.choices = choices;
  }

  public int numberOfChoices() {
    return choices;
  }
}
