public class DoubleLinkedList extends AbstractLink {
    public Link last;

    public void insert(int id, double dd) {
        Link newLink = new Link(id, dd);
        if (empty())
            last = newLink;

        newLink.next = first;
        first = newLink;
    }

    public void append(int id, double dd) {
        Link newLink = new Link(id, dd);
        if (empty())
            first = newLink;
        else
            last.next = newLink;
        last = newLink;
    }

    @Override
    public Link remove() throws Exception {
        if (empty())
            throw new Exception("List is empty");

        Link temp = first;
        if (first.next == null)
            last = null;

        first = first.next;
        return temp;
    }

}
