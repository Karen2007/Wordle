package Aufgabe3;

import java.net.URL;
import java.util.Scanner;
import java.util.ArrayList;

public class OnlineWordPool {
    public static String[] getWordsFromURL(String urlString) {
        ArrayList<String> words = new ArrayList<>();

        try {
            URL url = new URL(urlString);
            // Open the online stream and read it with scanner
            Scanner sc = new Scanner(url.openStream());

            while (sc.hasNextLine()) {
                String word = sc.nextLine().trim().toUpperCase();
                // filter and choose only 5-letter words (just in case)
                if (word.length() == 5) {
                    words.add(word);
                }
            }
            sc.close();
        } catch (Exception e) {
            System.out.println("Error fetching words: " + e.getMessage());
            // Return a "safe" word in the case something goes wrong, so the game doesn't crash
            return new String[]{"APPLE"};
        }

        return words.toArray(new String[0]);
    }
}