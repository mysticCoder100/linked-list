public class Main {
    public static void main(String[] args) throws Exception {
//        simpleLinkedListApp();
//        doubleLinkedListApp();
        doublyLinkedListApp();
    }

    public static void simpleLinkedListApp() throws Exception {
        LinkedList linkedList = new LinkedList();

        linkedList.insert(1, 3.54);
        linkedList.insert(2, 332.5445);
        linkedList.insert(3, 23.5445);
        linkedList.insert(4, 23.5445);
        linkedList.insert(5, 23.5445);
        linkedList.insert(6, 23.5445);
        linkedList.insert(7, 23.5445);
        linkedList.insert(8, 23.5445);
        linkedList.insert(9, 23.5445);
        linkedList.insert(10, 23.5445);

        linkedList.display();

        linkedList.delete(7);
        linkedList.delete(3);

        linkedList.display();
    }

    public static void doubleLinkedListApp() throws Exception {
        DoubleLinkedList linkedList = new DoubleLinkedList();

        linkedList.insert(1, 3.54);
        linkedList.insert(2, 332.5445);
        linkedList.insert(3, 23.5445);
        linkedList.insert(4, 23.5445);
        linkedList.insert(5, 23.5445);
        linkedList.insert(6, 23.5445);

        linkedList.display();

        linkedList.remove();
        linkedList.remove();

        linkedList.display();
    }

    public static void doublyLinkedListApp() throws Exception {
        DoublyLinkList linkedList = new DoublyLinkList();

        linkedList.insertFirst(1, 3.54);
        linkedList.insertFirst(2, 332.5445);
        linkedList.insertFirst(3, 23.5445);
        linkedList.insertFirst(4, 23.5445);
        linkedList.insertFirst(5, 23.5445);
        linkedList.insertFirst(6, 23.5445);

        linkedList.display();
        System.out.println();
        linkedList.deleteFirst();
        linkedList.display();
    }
}