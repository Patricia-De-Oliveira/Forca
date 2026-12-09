package br.com.quizforca.state;

final class LostState implements GameState {
    @Override
    public GameStatus getStatus() {
        return GameStatus.LOST;
    }

    @Override
    public GuessResult guessLetter(GameContext game, char letter) {
        return GuessResult.GAME_FINISHED;
    }
}
