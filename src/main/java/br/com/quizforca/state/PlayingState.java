package br.com.quizforca.state;

final class PlayingState implements GameState {
    @Override
    public GameStatus getStatus() {
        return GameStatus.PLAYING;
    }

    @Override
    public GuessResult guessLetter(GameContext game, char letter) {
        return game.applyGuess(letter);
    }
}
