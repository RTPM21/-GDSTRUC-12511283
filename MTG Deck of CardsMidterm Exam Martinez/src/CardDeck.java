public class CardDeck {
    private MTGCard[] stack;
    private int top;

    public CardDeck(int capacity) {
        stack = new MTGCard [capacity];
    }

    public void push(MTGCard card){
        stack [top++] = card;
    }

    public MTGCard pop(){
        MTGCard card = stack [--top];
        stack [top ] = null;
        return card;
    }

    public boolean isEmpty(){ return top == 0;}
    public int size() { return top;}

}



