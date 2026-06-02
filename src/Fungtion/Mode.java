package Fungtion;

import java.util.ArrayList;
import java.util.Random;

public class Mode extends ShowResult {
    //Class needed
    private final Random random = new Random();
    private final Sentences sentences = new Sentences();
    private final ShowTypo typo = new ShowTypo();

    // Configuration Constants
    private static final int MAX_SENTENCES = 5;
    private static final int STARTING_LIVES = 3;
    //Selecting modes
    public void gameModes() {
        System.out.println("\n[ DIFFICULTY LEVELS ]");
        pause(300);
        System.out.println(" [1] BEGINNERS (EASY): 50 SEC EACH SENTENCE ");
        pause(300);
        System.out.println(" [2] AVERAGE (NORMAL): 40 SEC EACH SENTENCE");
        pause(300);
        System.out.println(" [3] EXPERT (HARD): 30 SEC EACH SENTENCE");
        System.out.println("---------------------------------");

        System.out.print("> INPUT LEVEL (1-3): ");
        String choice = scn.nextLine();

        System.out.print("\n> RECONFIGURING ENGINE");
        for (int i = 0; i < 3; i++) {
            pause(400);
            System.out.print(".");
        }

        switch (choice) {
            case "1" -> runGame(sentences.easyMode(), "EASY", 50);
            case "2" -> runGame(sentences.normalMode(), "NORMAL", 40);
            case "3" -> runGame(sentences.hardMode(), "HARD", 30);
            default -> {
                System.out.println("\n> INVALID CHOICE! DEFAULTING TO NORMAL.");
                runGame(sentences.normalMode(), "NORMAL", 40);
            }
        }
    }
    //For increment and decrement of lives
    private void applyPenalty() {
        setWrongCount(getWrongCount() + 1);
        setLives(getLives() - 1);
    }
    //Hearts display
    private void displayStats() {
        System.out.print("                                                         HP: ");
        for (int i = 0; i < getLives(); i++) System.out.print("❤ ");
        System.out.println();
    }
    //To show to the user the header
    private void printHeader(String mode, int limit) {
        System.out.println("\n\n                                                           ═════════════════════════════════════════");
        System.out.println("                                                                       [ " + mode + "_MODE ]              ");
        System.out.println("                                                                   - TIME LIMIT: " + limit + " SECS -          ");
        System.out.println("                                                           ═════════════════════════════════════════");
    }
    //For getting the value for show result
    private void finalizeGame(String modeName) {
        displayFinalResults(getTotalWpm(), getTotalAccuracy(), MAX_SENTENCES, getCount(), getWrongCount(), getLives());

        if (getLives() <= 0) {
            System.out.println("\n                                                         GAME OVER: YOU RAN OUT OF LIVES!");
        } else {
            System.out.println("\n                                                         MISSION COMPLETE: " + modeName + " SECURED.");
        }
        pause(1000);
    }
    //System Calculation
    public void runGame(ArrayList<String> sentenceList, String modeName, int timeLimit) {
        // Initialize Game State
        setLives(STARTING_LIVES);
        setCount(0);
        setWrongCount(0);
        setTotalWpm(0);
        setTotalAccuracy(0);

        String lastSentence = "";
        //Print the header
        printHeader(modeName, timeLimit);
        pause(600);
        System.out.println("                                                              Type accurately and fast to survive.\n");

        //While loop for checking the Life and right sentence
        while (getCount() < MAX_SENTENCES && getLives() > 0) {
            // Get a unique random sentence
            String targetSentence;
            // Getting the random sentence and do while loop for checking the (targetSentence.equals(lastSentence)
            // To prevent the repeating sentence
            do {
                targetSentence = sentenceList.get(random.nextInt(sentenceList.size()));
            } while (targetSentence.equals(lastSentence));

            lastSentence = targetSentence;

            displayStats();
            System.out.println("                                                         Sentence [" + (getCount() + 1) + "/" + MAX_SENTENCES + "]:");
            System.out.println("                                                          " + targetSentence);
            System.out.print("                                                   INPUT> ");

            long startTime = System.currentTimeMillis();
            String input = scn.nextLine();
            double secondsTaken = (System.currentTimeMillis() - startTime) / 1000.0;

            // Logic handling moved to a helper method for clarity
            handleInput(input, targetSentence, secondsTaken, timeLimit);

            if (getLives() <= 0) break;
            pause(500);
        }
        finalizeGame(modeName);
    }

    // --- HELPER METHODS ---
    // For checking the User Input
    private void handleInput(String input, String target, double time, int limit) {
        if (input.equals(target)) {
            if (time <= limit) {
                System.out.printf("                                                          >>ACCEPTED! %.2fs!%n", time);
                setTotalWpm(getTotalWpm() + calculateWPM(input.length(), time));
                setTotalAccuracy(getTotalAccuracy() + calculateAccuracy(target, input));
                setCount(getCount() + 1);
            } else {
                System.out.printf("                                                          >>TOO SLOW! (-1 HEART) (%.2fs)%n", time);
                applyPenalty();
            }
        } else {
            System.out.println("                                                          >> THERE WAS A TYPO. (-1 HEART)");
            typo.showTypo(target, input);
            applyPenalty();
        }
    }
}