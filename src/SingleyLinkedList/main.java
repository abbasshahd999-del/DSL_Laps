package SingleyLinkedList;

public class main {
    public static void main(String[] args) {
        SingleyLinkedList<Integer> slist=new SingleyLinkedList<Integer>();
        slist.addFirst(10);
        slist.addFirst(20);
        slist.addFirst(30);
        slist.addFirst(40);
        System.out.println(slist.getFirst());
        System.out.println(slist.getLast());
    }
}
