public class App {
    public static void main(String[] args) throws Exception {
        DoublyLinkedList l1 = new DoublyLinkedList();

        l1.addNodeByTail(1);
        l1.addNodeByTail(2);
        l1.addNodeByTail(3);
        l1.addNodeByHead(0);

        // System.out.println();

        l1.printAll();
        // l1.printByPosition();
    }
}
