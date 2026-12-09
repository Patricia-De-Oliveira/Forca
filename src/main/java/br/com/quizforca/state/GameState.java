package br.com.quizforca.state;

interface GameState {
    GameStatus getStatus();

    GuessResult guessLetter(GameContext game, char letter);
}
