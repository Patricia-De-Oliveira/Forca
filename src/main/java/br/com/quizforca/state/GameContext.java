package br.com.quizforca.state;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;

public final class GameContext {
    private String answer;
    private int maxMistakes;
    private int mistakes;
    private final Set<Character> guessedLetters = new LinkedHashSet<>();
    private GameState state = new WaitingForLetterState();

    public GameContext(String answer, int maxMistakes) {
        configureRound(answer, maxMistakes);
    }

    public GuessResult guessLetter(char letter) {
        return state.guessLetter(this, letter);
    }

    public GameStatus getStatus() {
        return state.getStatus();
    }

    public String getMaskedWord() {
        StringBuilder maskedWord = new StringBuilder(answer.length());
        for (char letter : answer.toCharArray()) {
            maskedWord.append(!Character.isLetter(letter) || guessedLetters.contains(letter)
                    ? letter
                    : '_');
        }
        return maskedWord.toString();
    }

    public Set<Character> getGuessedLetters() {
        return Collections.unmodifiableSet(new LinkedHashSet<>(guessedLetters));
    }

    public int getMistakes() {
        return mistakes;
    }

    public int getMaxMistakes() {
        return maxMistakes;
    }

    public int getRemainingMistakes() {
        return maxMistakes - mistakes;
    }

    public boolean hasWon() {
        return state.getStatus() == GameStatus.WON;
    }

    public boolean hasLost() {
        return state.getStatus() == GameStatus.LOST;
    }

    public void restart() {
        resetRound();
    }

    public void continueWith(String nextAnswer, int nextMaxMistakes) {
        if (!hasWon()) {
            throw new IllegalStateException("A próxima rodada só pode começar após uma vitória.");
        }
        configureRound(nextAnswer, nextMaxMistakes);
    }

    GuessResult beginWithLetter(char letter) {
        char normalizedLetter = Character.toUpperCase(letter);
        if (!Character.isLetter(normalizedLetter)) {
            return GuessResult.INVALID;
        }
        state = new PlayingState();
        return applyGuess(normalizedLetter);
    }

    GuessResult applyGuess(char letter) {
        char normalizedLetter = Character.toUpperCase(letter);
        if (!Character.isLetter(normalizedLetter)) {
            return GuessResult.INVALID;
        }
        if (!guessedLetters.add(normalizedLetter)) {
            return GuessResult.REPEATED;
        }
        if (answer.indexOf(normalizedLetter) >= 0) {
            if (hasGuessedWord()) {
                state = new WonState();
                return GuessResult.WON;
            }
            return GuessResult.CORRECT;
        }

        mistakes++;
        if (mistakes >= maxMistakes) {
            state = new LostState();
            return GuessResult.LOST;
        }
        return GuessResult.INCORRECT;
    }

    private void configureRound(String answer, int maxMistakes) {
        if (answer == null || answer.isBlank()) {
            throw new IllegalArgumentException("A palavra da rodada não pode ser vazia.");
        }
        String normalizedAnswer = answer.trim().toUpperCase(Locale.ROOT);
        if (normalizedAnswer.chars().noneMatch(Character::isLetter)) {
            throw new IllegalArgumentException("A resposta precisa conter pelo menos uma letra.");
        }
        if (maxMistakes <= 0) {
            throw new IllegalArgumentException("O limite de erros precisa ser maior que zero.");
        }

        this.answer = normalizedAnswer;
        this.maxMistakes = maxMistakes;
        resetRound();
    }

    private void resetRound() {
        guessedLetters.clear();
        mistakes = 0;
        state = new WaitingForLetterState();
    }

    private boolean hasGuessedWord() {
        return answer.chars()
                .filter(Character::isLetter)
                .allMatch(letter -> guessedLetters.contains((char) letter));
    }
}
