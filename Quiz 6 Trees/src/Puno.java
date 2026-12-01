public class Puno {

    private Node root;


    public void insert (int value){
        if (root == null) {
            root = new Node(value);
        }
        else{
            root.insert(value);
        }
    }


    public void traverseInOrder(){
        if (root != null){
            root.traverseInOrder();
        }
    }


    public Node get(int value){
        if (root != null){
            return root.get(value);
        }
        return null;
    }

    public Node getMin(){ return getMin(root); }

    public Node getMin(Node node){
        if (node == null) { return null; }

        if (node.getkaliwangAnak() == null) { return node; }
        return getMin(node.getkaliwangAnak());
    }

    public Node getMax(){
        return getMax(root);
    }

    public Node getMax(Node node){
        if (node == null) { return null;}

        if (node.getkananAnak() == null){ return node; }
        return getMax(node.getkananAnak());
    }

    public void traverseInOrderPaBaba(){
        if (root != null){
            root.traverseInOrderPaBaba();
        }

    }


}
