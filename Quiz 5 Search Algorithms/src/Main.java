import java.awt.*;
import java.util.Locale;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        String[] MTGCards = {
                "The One Ring - Legendary Artifact ", "Sol Ring - Artifact ",
                "Mox Jasper - Artifact ", "Worn Powerstone - Artifact ",
                "Goldvein Pick - Artifact Equipment ", "The Reaver Cleaver - Artifact Equipment ",
                "Coin of Mastery - Artifact ", "Ruby Medallion - Artifact ",
                "Herald's Horn - Legendary Artifact ", "Hazoret's Monument - Legendary Artifact ",

                "Desolation of Smaug - Sorcery ", "Reckless Endeavor - Sorcery ",
                "Blasphemous Act - Sorcery ", "Seize the Day - Sorcery ",
                "Great Train Heist - Instant ", "Savage Beating - Instant ", "Full Throttle - Sorcery ",
                "Jeska's Will - Sorcery ", "Lightning Bolt - Instant ", "Big Score - Instant ",

                "Smaug The Magnificent - Legendary Creature Dragon",
                "Ancient Copper Dragon - Creature Dragon ", "Cavern Hoard Dragon - Creature Dragon ",
                "Goldspan Dragon - Creature Dragon ", "Ganax Astral Hunter - Legendary Creature Dragon ",
                "Hellkite Tyrant - Creature Dragon ", "Goldlust Triad - Creature Dragon ",
                "Xorn - Creature Elemental ", "Generous Plunderer - Creature Human Rogue ",
                "Professional Face Breaker - Creature Human Warrior " };

        Scanner scanner = new Scanner (System.in);
        System.out.print("\n\n Type a word or letter like Dragon, artifact, or just A, to gather the magic whoaAaAaAa" +
                "\n The search algorithm will show you all of the Magic The Gathering cards in that category" +
                "\n\nPossible key words: \nCreature, Artifact, Sorcery, and Instant\n");
        String search = scanner.nextLine();
        GatheringTheMagic(MTGCards, search);



    }

    private static void GatheringTheMagic(String[] mtgCards, String search) {
        search = search.toLowerCase(Locale.ROOT);
        int gathered = 0;

        for (int i = 0; i < mtgCards.length; i ++){
            if (mtgCards[i].toLowerCase().contains(search)){
                System.out.println(mtgCards[i]);
                gathered ++;
            }
        }
        
        if (gathered == 0) {
            System.out.println("You did not gather the magic ._. ");
        }
        else {
            System.out.println("Cards gathered: " + gathered);
        }
        if (gathered >= 27) {
            System.out.println("ACHIEVEMENT - MTG Legendary Super Master");
        } else if (gathered >= 17) {
            System.out.println("ACHIEVEMENT - Magic Card Hoarder ");
        } else if (gathered >= 7) {
            System.out.println("ACHIEVEMENT - Gathered the magic");
        }
    }

    public static int linearSearch (int[] input, int value){
        for (int i = 0; i < input.length; i++){
            if (input[i] == value) { return i; }
        }
        return -1;
    }

    public static int binarySearch (int[] input, int value){
        int start = 0;
        int end = input.length - 1;

        while (start <= end){
            int middle = (start + end) / 2;

            if (input[middle] == value){
                return middle;
            }

            // value might be at left half
            else if (value < input[middle]){
                end = middle -1;
            }

            //value might be at right half
            else if (value > input[middle]) {
                start = middle + 1;
            }
        }

        return -1;


    }


}
