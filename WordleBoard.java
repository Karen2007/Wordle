package Aufgabe3;

public class WordleBoard {

    private static final int NUM_LETTER_PER_WORD = 5;
    private static final int NUM_MAX_TRIES = 6;
    private static final int LETTER_SIZE = 100;

    private String solution;
    private LetterBox[][] letters;
    private String currentInput = "";
    private int currentTry = 0;

    public WordleBoard(String solution) {
        this.solution = solution.toUpperCase();
        setupLetterBoxes();
    }

    public String getSolution() {
        return solution;
    }


    // Set up the letter to draw them on the canvas
    public void setupLetterBoxes() {
        letters = new LetterBox[NUM_LETTER_PER_WORD][NUM_MAX_TRIES];
        for (int i = 0; i < NUM_LETTER_PER_WORD; i++) {
            for (int j = 0; j < NUM_MAX_TRIES; j++) {
                letters[i][j] = new LetterBox(i * LETTER_SIZE, j * LETTER_SIZE, LETTER_SIZE);
            }
        }
    }

    // Draw the boxes
    public void draw() {
        for (int i = 0; i < letters.length; i++) {
            for (int j = 0; j < letters[0].length; j++) {
                letters[i][j].draw();
            }
        }
    }


    // Handle the event where the user presses enter
    public boolean handleEnter() {
        boolean gameFinished = false;

        if (currentInput.length() == NUM_LETTER_PER_WORD) {
            gameFinished = checkLetters();
            currentTry++;
            currentInput = "";
        }

        return gameFinished;
    }

    // Compare the guess with the solution
    public boolean checkLetters() {
        if (currentInput.equals(solution)) {
            win();
            return true;
        } else {
            checkLetterByLetter();
            return false;
        }
    }


    // Print a winning message and color all squares green
    public void win() {
        for (int i = 0; i < NUM_LETTER_PER_WORD; i++) {
            letters[i][currentTry].setCorrect();
        }

        System.out.println("You win!");
    }


    // Compare our guess with the solution and color the letterboxes accordingly
    public void checkLetterByLetter() {
        for (int i = 0; i < currentInput.length(); i++) {
            char inputChar = currentInput.charAt(i);
            char solutionChar = solution.charAt(i);

            if (inputChar == solutionChar) {
                letters[i][currentTry].setCorrect();
            } else if (solution.contains(inputChar + "")) {
                letters[i][currentTry].setSemiCorrect();
            } else {
                letters[i][currentTry].setWrong();
            }
        }
    }


    // Delete the last letter when the user presses backspace
    public void handleBackspace() {
        if (!currentInput.isEmpty()) {
            currentInput = currentInput.substring(0, currentInput.length() - 1);
            letters[currentInput.length()][currentTry].setLetter(' ');
        }
    }

    // Add a letter when the user types
    public void appendLetter(char letter) {
        if (currentInput.length() < NUM_LETTER_PER_WORD && currentTry < NUM_MAX_TRIES) {
            currentInput = (currentInput + letter).toUpperCase();
            letters[currentInput.length() - 1][currentTry].setLetter(letter);
        }
    }
}
