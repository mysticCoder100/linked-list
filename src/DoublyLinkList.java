public class DoublyLinkList {
    DoublyLink first;
    DoublyLink last;

    public boolean empty() {
        return first == null;
    }

    public void insertFirst(int id, double dd) {
        DoublyLink newLink = new DoublyLink(id, dd);

        if (empty())
            last = newLink;
        else
            first.prev = newLink;
        newLink.next = first;
        first = newLink;
    }

    public void insertLast(int id, double dd) {
        DoublyLink newLink = new DoublyLink(id, dd);
        if (empty())
            first = newLink;
        else
            last.next = newLink;
        newLink.prev = last;
        last = newLink;
    }

    public boolean insertAfter(int id, double dd, int search) {
        DoublyLink current = first;
        DoublyLink newLink = new DoublyLink(id, dd);

        while (current.iData != search) {
            current = current.next;
            if (current == null) {
                return false;
            }
        }

        if (current == last)
            last = newLink;
        else
            current.next.prev = newLink;

        newLink.next = current.next;
        newLink.prev = current;
        current.next = newLink;

        return true;
    }

    public DoublyLink deleteFirst() {
        DoublyLink temp = first;
        if (first.next == null)
            last = null;
        else
            first.next.prev = null;

        first = first.next;
        return temp;
    }

    public DoublyLink deleteLast() {
        DoublyLink temp = last;
        if (first.next == null)
            first = null;
        else
            last.prev.next = null;

        last = last.prev;
        return temp;
    }

    public DoublyLink deleteKey(int d) {
        DoublyLink current = first;

        while (current.iData != d) {
            current = current.next;
            if (current == null)
                return null;
        }

        if (current == first)
            first = current.next;
        else
            current.prev.next = current.next;

        if (current == last)
            last = current.prev;
        else
            current.next.prev = current.prev;

        return current;
    }


    public void display() {
        DoublyLink currentLink = first;
        while (currentLink != null) {
            currentLink.display();
            currentLink = currentLink.next;
        }
    }
}
