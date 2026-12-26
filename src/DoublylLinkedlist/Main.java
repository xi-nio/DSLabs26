package DoublyLinkedList;

public class Main {

    public static void main(String[] args) {

        DoublyLinkedList<Integer> dlist = new DoublyLinkedList<>();

        dlist.addFirst(1);
        dlist.addFirst(7);
        dlist.addFirst(68);

        dlist.addLast(0);
        dlist.addLast(87);

        System.out.println(dlist.getLast());
        System.out.println(dlist.getFirst());

        dlist.removeFirst();
        dlist.removeLast();

        dlist.display();
    }
}