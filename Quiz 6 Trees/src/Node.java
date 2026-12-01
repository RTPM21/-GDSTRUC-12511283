public class Node {
    private int data;
    private Node kananAnak;
    private Node kaliwaAnak;

    
    public void insert (int value){
        if (value == data){ 
            return; 
        }
        
        if(value < data){
            if (kaliwaAnak == null){
                kaliwaAnak = new Node(value);
            }
            else {
                kaliwaAnak.insert(value);
            }
        }
        else {
            if (kananAnak == null){
                kananAnak = new Node(value);
            }
            else {
                kananAnak.insert(value);
            }
        }
    }
    
    
    public void traverseInOrder(){
        if (kaliwaAnak != null) {
            kaliwaAnak.traverseInOrder();
        }
        System.out.println("data: " + data);

        if(kananAnak != null){
            kananAnak.traverseInOrder();
        }
    }

    public void traverseInOrderPaBaba(){
        if (kananAnak != null){
            kananAnak.traverseInOrderPaBaba();
        }
        System.out.println ("data: " + data);

        if (kaliwaAnak != null) {
            kaliwaAnak.traverseInOrderPaBaba();
        }
    }

    public Node get (int value){
        if (value == data) {
            return this;
        }
        if (value < data){
            if (kaliwaAnak != null){
                return kaliwaAnak.get(value);
            }
        }
        else {
            if (kananAnak != null){
                return kananAnak.get(value);
            }
        }
        return null;
    }

    public Node(int _data){
        this.data = _data;
    }


    public Node getkaliwangAnak() {
        return kaliwaAnak;
    }

    public void setkaliwangAnak(Node kaliwangAnak) {
        this.kaliwaAnak = kaliwangAnak;
    }

    public Node getkananAnak() {
        return kananAnak;
    }

    public void setkananAnak(Node kananAnak) {
        kananAnak = kananAnak;
    }

    public int getData() {
        return data;
    }

    public void setData(int data) {
        this.data = data;
    }
    @Override
    public String toString() {
        return "Node{" +
                "data=" + data +
                '}';
    }




}

