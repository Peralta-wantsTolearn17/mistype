package Fungtion;

import java.util.Scanner;

public abstract class GameComponent {
    // Shared Scanner for all classes (Static para isa lang sa memory)
    protected static final Scanner scn = new Scanner(System.in);

    public void pause(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    //Abstract start
    public abstract void start();
}
