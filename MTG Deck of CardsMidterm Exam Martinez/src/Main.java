
import java.util.Random;
import java.util.ArrayList;
// basing this on mtg kung nakakalito para maganado ako yeahh haha
public class Main {

    public static void main(String[] args) {
        CardDeck deck = new CardDeck (30);
        CardDeck graveyardPile = new CardDeck (30);
        ArrayList <MTGCard> hand = new ArrayList<>();
        Random random = new Random();

        String[] names = {
                "The One Ring", "Sol Ring", "Mox Jasper", "Worn Powerstone",
                "Goldvein Pick", "The Reaver Cleaver", "Coin of Mastery",
                "Ruby Medallion", "Herald's Horn", "Hazoret's Monument",


                "Desolation of Smaug", "Reckless Endeavor", "Blasphemous Act",
                "Seize the Day", "Great Train Heist", "Savage Beating", "Full Throttle",
                "Jeska's Will", "Lightning Bolt", "Big Score",



                "Smaug The Magnificent", "Ancient Copper Dragon", "Cavern Hoard Dragon",
                "Goldspan Dragon", "Ganax Astral Hunter", "Hellkite Tyrant", "Goldlust Triad",
                "Xorn", "Generous Plunderer", "Professional Face Breaker" };

        for (int i =0; i < 30; i ++) {deck.push (new MTGCard(names[random.nextInt (names.length)]));}
        int turn = 1;

        while (!deck.isEmpty()){
            int command = random.nextInt (3);
            int x = random.nextInt (5) + 1;
            String turnPlay = "";

            System.out.println("\n -x-x-x- TURN " + turn + " -x-x-x- ");

            if (command == 0) {
                turnPlay = "Draw " + x + " from deck";
                for (int i = 0; i < x && !deck.isEmpty(); i++) {
                    hand.add(deck.pop());
                }
            }

            else if (command == 1) {
                turnPlay = "Discard " + x + " from hand";
                for (int i = 0; i < x && !hand.isEmpty(); i++) {
                    MTGCard card = hand.remove (hand.size() - 1);
                    graveyardPile.push(card);
                }
            }

            else {
                turnPlay = "Flash " + x + " from graveyard";
                for (int i = 0; i < x && !graveyardPile.isEmpty(); i++) {
                    hand.add(graveyardPile.pop());
                }
            }

            System.out.println("\nTurn play: " + turnPlay);
            System.out.println("Cards left in deck: " + deck.size());
            System.out.println("Cards in graveyard: " + graveyardPile.size());
            System.out.println("\nCards in hand: " + hand.size());

            for (MTGCard card : hand) { System.out.println(card); }
            turn ++;



        }
        System.out.println("\nDecked out \nwala na Magawa ubos na e");



//        ArrayStack stack = new ArrayStack(5);
//        LinkedStack stack = new LinkedStack();
//
//        stack.push(new Player(1, "DragonicTYLord", 77));
//        stack.push(new Player(2, "GallopingBerg", 67));
//        stack.push(new Player(3, "DeckOutGod", 69));
//        stack.push(new Player(4, "SolidifiedWater", 49));
//
//
//        stack.printStack();
//        System.out.println("\nPopping: " + stack.pop());
//        stack.printStack();
//        System.out.println("\nPeeking: " + stack.peek());




    }
}










