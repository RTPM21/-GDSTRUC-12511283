import java.util.Scanner;
import java.util.Random;


public class Main {
    public static void main(String[] args) {
        ArrayQueue queue = new ArrayQueue(5); // yung que for 5 players
        Random random = new Random(); //yung random number generator
        Scanner scanner = new Scanner(System.in); // this for da waiting for enter input set up

        int gameNum = 0;
        int playerID = 1;
        int turn = 1;

        while (gameNum < 10) {
            System.out.println (" -x-x-x- TURN " + turn + " -x-x-x- ");
            int x = random.nextInt (7) + 1;

            for (int i = 0; i < x; i++){
                queue.add(new Player(playerID, "Player "
                        + playerID, random.nextInt(100) + 1));
                playerID++;
            }
            System.out.println (queue.size() + " players matchmaking:");
            queue.printQueue();

            while (queue.size() >= 5 && gameNum < 10){
                gameNum++;
                System.out.println ("\n -x-x-x- GAME " + gameNum + " STARTED -x-x-x-");

                for (int i = 0; i < 5; i++) { System.out.println(queue.remove()); }
            }

            System.out.println("\nEnter for the next turn ._. ");
            scanner.nextLine();
            System.out.println();
            turn++;
        }


//        queue.add(new Player(1, "DragonicTYLord", 77));
//        queue.add(new Player(2, "GallopingBerg", 67));
//        queue.add(new Player(3, "DeckOutGod", 69));
//        queue.add(new Player(4, "SolidifiedWater", 49));
//
//        queue.printQueue();
//        queue.add(new Player(5, "TOX1K", 11));
//
//        System.out.println("\nAfter adding element: ");
//        queue.printQueue();
//
//        queue.remove();
//        System.out.println("\nAfter popping: ");
//        queue.printQueue();
//
//        System.out.println("\nAfter popping: " + queue.remove());
//        queue.printQueue();
    }
}




