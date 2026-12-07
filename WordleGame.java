/*
 * WordleGame(String secret)
 * getGuessesLeft(), isSolved()
 * boolean isOver()
 * String guess(String word)
 */

public class WordleGame {

    private String secret;
    private int guessesLeft;
    private boolean solved;

    public WordleGame(String secret) {
        this.secret = secret;
        this.guessesLeft = 6;
        this.solved = false;
    }

    public int getGuessesLeft() {
        return guessesLeft;
    }

    public boolean isSolved() {
        return solved;
    }

    public boolean isOver() {
        return solved || guessesLeft == 0;
    }

    public String guess(String word) {
		
        if (isOver()) {
            return "GAME OVER";
        }

        guessesLeft--;

        if (word.equals(secret)) {
            solved = true;
        }

        String pattern = "";
        
        for (int i = 0; i < 5; i++) {
            String letter = word.substring(i, i + 1);
            if (letter.equals(secret.substring(i, i + 1))) {
                pattern += "G";
            } else if (secret.indexOf(letter) != -1) {
                pattern += "Y";
            } else {
                pattern += "-";
            }
        }
        return pattern;
    }
}
