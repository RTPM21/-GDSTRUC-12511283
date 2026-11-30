public class Main {
    public static void main(String[] args) {

        Player DragonicTYLord = new Player(777, "Dragons", 77);
        Player GallopingBerg = new Player(6677, "Ber Gallops", 67);
        Player DeckOutGod = new Player(96, "DeckOutGodz", 69);
        Player SolidWater = new Player(4389, "SolWatr", 49);
        Player T0X1K0 = new Player(101, "TK TOXIC", 11);


        SimpleHashTable hashtable = new SimpleHashTable();
        hashtable.put(DragonicTYLord.getUserName(), DragonicTYLord);
        hashtable.put(GallopingBerg.getUserName(), GallopingBerg);
        hashtable.put(DeckOutGod.getUserName(), DeckOutGod);
        hashtable.put(SolidWater.getUserName(), SolidWater);
        hashtable.put(T0X1K0.getUserName(), T0X1K0);

        hashtable.printHashTable();
        System.out.println("\nRemoved: " + hashtable.remove("DeckOutGodz"));
        hashtable.printHashTable();
        System.out.println("The player at element 2 \nstored player @df67ko whatever \ndidnt show up so yeahh na tangal siya");


//        hashtable.printHashTable();
//        System.out.println(hashtable.get("TK TOXIC"));
//        System.out.println(hashtable.get("SolWatr"));
    }
}


