package Aufgabe3;


import de.ur.mi.oop.colors.Color;
import de.ur.mi.oop.colors.Colors;
import de.ur.mi.oop.graphics.Label;
import de.ur.mi.oop.graphics.Rectangle;

public class LetterBox extends Rectangle {

    // Constants
    private static final int FONT_SIZE = 20;
    private static final Color FONT_COLOR = Colors.WHITE;
    private static final Color LETTER_COLOR_DEFAULT = Colors.TRANSPARENT;
    private static final Color LETTER_COLOR_WRONG = Colors.GREY;
    private static final Color LETTER_COLOR_CORRECT = Colors.GREEN;
    private static final Color LETTER_COLOR_SEMI = Colors.ORANGE;
    private static final Color BORDER_COLOR = new Color(50, 62, 89);
    private static final int BORDER_WIDTH = 5;
    private static final float LABEL_OFFSET_X = 0.35f;
    private static final float LABEL_OFFSET_Y = 0.65f;
    private static final String FONT_NAME = "Courier New Bold";


    // Instance vars
    private Label label;


    // Constructor
    public LetterBox(int x, int y, int size) {
        super(x, y, size, size, LETTER_COLOR_DEFAULT);
        setBorder(BORDER_COLOR, BORDER_WIDTH);
        label = new Label(x + size * LABEL_OFFSET_X, y + size * LABEL_OFFSET_Y, "", FONT_COLOR);
        label.setFontSize(FONT_SIZE);
        label.setFont(FONT_NAME);
    }

    @Override
    public void draw() {
        super.draw();
        label.draw();
    }

    // Setter methods

    public void setCorrect() {
        setColor(LETTER_COLOR_CORRECT);
    }

    public void setSemiCorrect() {
        setColor(LETTER_COLOR_SEMI);
    }

    public void setWrong() {
        setColor(LETTER_COLOR_WRONG);
    }

    public void setLetter(char letter) {
        label.setText(String.valueOf(letter).toUpperCase());
    }
}
