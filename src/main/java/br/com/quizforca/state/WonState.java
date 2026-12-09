package br.com.quizforca.state;

final class WonState implements GameState {
    @Override
    public GameStatus getStatus() {
        return GameStatus.WON;
    }

    @Override
    public GuessResult guessLetter(GameContext game, char letter) {
        return GuessResult.GAME_FINISHED;
    }
}
