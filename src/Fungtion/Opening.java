package Fungtion;

public class Opening extends GameComponent{
    //ABSTRACT METHOD TO USE IT IN ONE METHOD
    @Override public void start(){
        GameStart();
    }
    public void GameStart() {
        //INTRO
        System.out.println("                                                         ╔═══════════════════════════════════════════╗");
        System.out.println("                                                         ║               M I S T Y P E               ║");
        System.out.println("                                                         ║          -- No Errors Allowed --          ║");
        System.out.println("                                                         ╚═══════════════════════════════════════════╝");
        System.out.println();
        System.out.print("> PLAYER NAME: ");
        String name = scn.nextLine().toUpperCase();//USER INPUT
        System.out.print("> WELCOME TO THE GAME, '" + name + "'");
        // DOT DOT DESIGN
        for (int i = 0; i < 3; i++) {
            pause(300);
            System.out.print(".");
        }
    }
}
