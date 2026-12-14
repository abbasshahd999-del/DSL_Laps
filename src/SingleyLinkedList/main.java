package SingleyLinkedList;

public class main {
    public static void main(String[] args) {
        SingleyLinkedList<Integer> slist=new SingleyLinkedList<Integer>();
        slist.addFirst(10);
        slist.addFirst(20);
        slist.addFirst(30);
        slist.addFirst(40);
        slist.addFirst(60);
        slist.addLast(80);
        slist.display();
    }
}
