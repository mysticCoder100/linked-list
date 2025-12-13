public class LinkedList extends AbstractLink {

    public void insert(int id, double dd) {
        Link newLink = new Link(id, dd);
        newLink.next = first;
        first = newLink;
    }
}
