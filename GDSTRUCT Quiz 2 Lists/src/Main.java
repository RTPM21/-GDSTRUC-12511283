import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args){

//        List<Player> playerList = new ArrayList<>();
//        playerList.add(new Player(1, "DragonicTYLord", 77));
//        playerList.add(new Player(2, "GallopingBerg", 67));
//        playerList.add(new Player(3, "DeckOutGod", 69));

        Player DragonicTYLord = new Player(1, "DragonicTYLord", 77);
        Player GallopingBerg = new Player(2, "GallopingBerg", 67);
        Player DeckOutGod = new Player(3, "DeckOutGod", 69);

        PlayerLinkedList playerLinkedList = new PlayerLinkedList();
        System.out.println ("Ammount of players: " + playerLinkedList.getSize());

        playerLinkedList.addToFront(DragonicTYLord);

        System.out.println ("\nDragonicTYLord ADDED ");
        System.out.println ("Amount of players: " + playerLinkedList.getSize());

        playerLinkedList.addToFront(GallopingBerg);
        System.out.println ("\nGallopingBerg ADDED ");
        System.out.println ("Amount of players: " + playerLinkedList.getSize());

        playerLinkedList.addToFront(DeckOutGod);
        System.out.println ("\nDeckOutGod ADDED ");
        System.out.println ("Amount of players: " + playerLinkedList.getSize());


        playerLinkedList.printList();



        System.out.println ("\n -x-x-x- REMOVE DECK OUT GOD -x-x-x-");
        playerLinkedList.removeFirst();

        playerLinkedList.printList();
        System.out.println ("whoaaa na tangal si DeckOutGod whoaaaa");

        System.out.println ("Amount of players: " + playerLinkedList.getSize());


        System.out.println("Did Deck out god survive getting deleted? " + playerLinkedList.contains(DeckOutGod));
        System.out.println("Where is he at then? " + playerLinkedList.indexOf(DeckOutGod));




//
//        playerLinkedList.addToFront(DragonicTYLord); to add a new player to the linked list

//        System.out.println ("Ammount of players: " + playerLinkedList.getSize()); to see the ammount of nodes in the linked list

//        playerLinkedList.printList(); to show the whole linked list

//        playerLinkedList.removeFirst(); to remove the first in the linked list

//        System.out.println("Did Deck out god survive getting deleted? " + playerLinkedList.contains(DeckOutGod)); to see if the node is in or out of the linked list

//        System.out.println("Where is he at then? " + playerLinkedList.indexOf(DeckOutGod)); by my understanding to see what position the node is at


//        playerLinkedList.addToFront(DragonicTYLord);
//        playerLinkedList.addToFront(GallopingBerg);
//        playerLinkedList.addToFront(DeckOutGod);

//        playerLinkedList.printList();


//        System.out.println(playerList.get(1));
//        playerList.add(2, new Player(553, "Arctis", 55));
//        playerList.remove(2);
//        System.out.println(playerList.contains(new Player(2, "GallopingBerg", 67)));
//        System.out.println(playerList.indexOf(new Player(2, "GallopingBerg", 67)));
//        playerList.forEach(player -> System.out.println(player));
//        for (Player p : playerList){
//            System.out.println(p);
//        }
    }
}
