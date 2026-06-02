package Fungtion;

public class Start extends GameComponent {

    // Instantiate objects once as class members
    private final Mode mode = new Mode();
    private final Opening open = new Opening();

    //Method Overriding
    @Override
    public void start() {
        boolean running = true;

        while (running) {
            // Core Game Loop
            open.GameStart();
            mode.gameModes();

            // Handle Post-Game Menu
            running = promptPlayAgain();
        }
    }

    /**
     * Handles the logic for restarting or exiting the game.
     * @return true to keep running, false to exit.
     */
    private boolean promptPlayAgain() {
        System.out.println("\n[ PLAY AGAIN? ]");
        pause(300);
        System.out.println(" [1] YES ");
        pause(300);
        System.out.println(" [2] NO");
        System.out.print("> INPUT: ");

        String restart = scn.nextLine();

        switch (restart) {
            case "1" -> {
                System.out.println("\n> REBOOTING SYSTEM...");
                pause(500);
                return true;
            }
            case "2" -> {
                System.out.println("\n> Thank you for playing. System shutting down...");
                pause(500);
                return false;
            }
            default -> {
                System.out.println("\n> INVALID INPUT. EXITING BY DEFAULT.");
                return false;
            }
        }
    }
}