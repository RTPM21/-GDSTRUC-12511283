public class Main {

    public static void main(String[] args){
        Puno puno = new Puno();


        puno.insert(25);
        puno.insert(17);
        puno.insert(29);
        puno.insert(10);
        puno.insert(16);
        puno.insert(-5);
        puno.insert(60);
        puno.insert(55);
        puno.insert(67);
        puno.insert(21);
        puno.insert(420);
        puno.insert(9000);


        puno.traverseInOrder();

        System.out.println(" Max: " + puno.getMax());
        puno.traverseInOrderPaBaba();


        System.out.println(" Min " + puno.getMin());
        puno.traverseInOrder();



//        puno.traverseInOrder();
//        System.out.println (puno.get(999999999));

    }

}

