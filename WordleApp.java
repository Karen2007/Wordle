package Aufgabe3;

import de.ur.mi.oop.app.GraphicsApp;
import de.ur.mi.oop.colors.Colors;
import de.ur.mi.oop.events.GraphicsAppKeyEvent;
import de.ur.mi.oop.events.KeyPressedEvent;
import de.ur.mi.oop.launcher.GraphicsAppLauncher;

import java.util.Scanner;

public class WordleApp extends GraphicsApp {

    private static final int FRAMERATE = 60;
    private static final int CANVAS_WIDTH = 500;
    private static final int CANVAS_HEIGHT = 600;

    private WordleBoard board;
    private boolean gameFinished = false;


    public static void main(String[] args) {
        GraphicsAppLauncher.launch();
    }

    @Override

    // Initialize the screen and choose a random word from the url
    public void initialize() {
        setFrameRate(FRAMERATE);
        setCanvasSize(CANVAS_WIDTH, CANVAS_HEIGHT);
        String[] dictionary = OnlineWordPool.getWordsFromURL("https://gist.github.com/cfreshman/a03ef2cba789d8cf00c08f767e0fad7b/raw/");
        int index = (int) (Math.random() * dictionary.length + 1);
        String solution = dictionary[index];
        board = new WordleBoard(solution);
    }

    @Override
    public void draw() {
        drawBackground(Colors.BLACK);
        board.draw();
    }


    @Override
    // Handle user inputs
    public void onKeyPressed(KeyPressedEvent event) {
        if (!gameFinished) {
            if (event.getKeyCode() == GraphicsAppKeyEvent.VK_ENTER) {
                gameFinished = board.handleEnter();
            } else if (event.getKeyCode() == GraphicsAppKeyEvent.VK_BACK_SPACE) {
                board.handleBackspace();
            } else if (event.getKeyChar() >= 'a' && event.getKeyChar() <= 'z'){
                board.appendLetter(event.getKeyChar());
            }
        }
    }
}
