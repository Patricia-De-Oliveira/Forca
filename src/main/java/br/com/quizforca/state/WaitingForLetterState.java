package br.com.quizforca.state;

final class WaitingForLetterState implements GameState {
    @Override
    public GameStatus getStatus() {
        return GameStatus.WAITING_FOR_LETTER;
    }

    @Override
    public GuessResult guessLetter(GameContext game, char letter) {
        return game.beginWithLetter(letter);
    }
}
