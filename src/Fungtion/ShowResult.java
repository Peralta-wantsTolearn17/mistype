package Fungtion;

public class ShowResult extends GameComponent {

    // For mode to use the game component
    @Override
    public void start() {
        // Implementation if needed
    }

    // Encapsulated fields for game statistics
    private int lives;
    private int count;
    private int wrongCount;
    private double totalWpm;
    private double totalAccuracy;
    // --- GETTERS ---
    public int getLives() { return lives; }
    public int getCount() { return count; }
    public int getWrongCount() { return wrongCount; }
    public double getTotalWpm() { return totalWpm; }
    public double getTotalAccuracy() { return totalAccuracy; }
    // --- SETTERS ---
    public void setLives(int lives) { this.lives = Math.max(0, lives); }
    public void setCount(int count) { this.count = count; }
    public void setWrongCount(int wrongCount) { this.wrongCount = wrongCount; }
    public void setTotalWpm(double totalWpm) { this.totalWpm = totalWpm; }
    public void setTotalAccuracy(double totalAccuracy) { this.totalAccuracy = totalAccuracy; }

    /**
     * Calculates Words Per Minute (WPM)
     * Standard: 1 word = 5 characters
     */

    public double calculateWPM(int totalChars, double seconds) {
        if (seconds <= 0) return 0;
        double minutes = seconds / 60.0;
        return (totalChars / 5.0) / minutes;
    }

    /**
     * Calculates Accuracy Percentage based on character matching
     */
    public double calculateAccuracy(String original, String typed) {
        if (original.isEmpty() && typed.isEmpty()) return 0;

        int correctChars = 0;
        int maxLength = Math.max(original.length(), typed.length());
        int minLength = Math.min(original.length(), typed.length());

        for (int i = 0; i < minLength; i++) {
            if (original.charAt(i) == typed.charAt(i)) {
                correctChars++;
            }
        }

        return ((double) correctChars / maxLength) * 100;
    }

    /**
     * Displays a formatted final performance summary
     */
    public void displayFinalResults(double totalWpm, double totalAccuracy, int rounds, int right, int wrong, int remainingHearts) {
        // Guard against division by zero if rounds is 0
        double avgWpm = (rounds > 0) ? totalWpm / rounds : 0;
        double avgAccuracy = (rounds > 0) ? totalAccuracy / rounds : 0;

        String border = "                                                           ═════════════════════════════════════════";

        System.out.println("\n\n" + border);
        System.out.println("                                                                     FINAL PERFORMANCE REPORT          ");
        System.out.println(border);

        // Display HP logic: Shows icons, or "NONE" if at 0
        System.out.print("                                                            >> REMAINING HEARTS: ");
        if (remainingHearts > 0) {
            System.out.println("❤ ".repeat(remainingHearts));
        } else {
            System.out.println("NONE (GAME OVER)");
        }

        // Display Stats
            System.out.println("                                                            >> SUCCESSFUL SENTENCES: " + right);
        System.out.println("                                                            >> FAILED ATTEMPTS:      " + wrong);
        System.out.printf("                                                            >> AVERAGE SPEED:        %.2f WPM\n", avgWpm);
        System.out.printf("                                                            >> AVERAGE ACCURACY:     %.2f%%\n", avgAccuracy);
        System.out.println(border);
    }
}