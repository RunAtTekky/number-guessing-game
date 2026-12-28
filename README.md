# Number Guessing Game

Idea from [roadmap.sh - Number Guessing Game](https://roadmap.sh/projects/number-guessing-game)

## Installation, compilation and running the application

```shell
# Clone the repository
git clone https://github.com/RunAtTekky/number-guessing-game
cd number-guessing-game

# Compile the source code
javac -d out $(fd -e java . src/main)

# Run the application
java -cp out NumberGuessingGameCLI
```