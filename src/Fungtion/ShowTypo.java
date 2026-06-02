package Fungtion;

public class ShowTypo {
    /**
     * Compares the original sentence and input sentence word by word.
     * Identifies the first mistake or missing word found.
     */
    //Linear search
    public void showTypo(String original, String input) {
        // Split strings into arrays by spaces
        String[] origWords = original.split(" ");
        String[] typedWords = input.split(" ");

        // Determine the loop length based on the original sentence
        for (int i = 0; i < origWords.length; i++) {
            // Check if the user missed a word entirely (ran out of input)
            if (i >= typedWords.length) {
                System.out.println("                                                          >> TYPO DETECTED: Missing words at the end!");
                return;
            }
            // Check if the current word is incorrect
            if (!origWords[i].equals(typedWords[i])) {
                System.out.println("                                                          >> TYPO DETECTED: '" + typedWords[i] + "' should be '" + origWords[i] + "'");
                return;
            }
        }
        // Check if the user typed EXTRA words at the end
        if (typedWords.length > origWords.length) {
            System.out.println("                                                          >> TYPO DETECTED: You typed extra words at the end!");
        }
    }
}