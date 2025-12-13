public abstract class AbstractLink {
    public Link first;

    abstract void insert(int id, double dd);

    public boolean empty() {
        return first == null;
    }

    public Link remove() throws Exception {
        if (empty())
            throw new Exception("List is empty");

        Link temp = first;
        first = temp.next;
        return temp;
    }

    public Link find(int key) {
        Link current = first;

        while (current.iData != key) {
            if (current.next == null) {
                return null;
            } else {
                current = current.next;
            }
        }
        return current;
    }

    public Link delete(int key) {
        Link prev = null;
        Link current = first;

        while (current.iData != key) {
            if (current.next == null) {
                return null;
            } else {
                prev = current;
                current = current.next;
            }
        }
        if (current == first) {
            first = current.next;
        } else {
            prev.next = current.next;
        }
        return current;
    }

    public void display() {
        Link currentLink = first;
        while (currentLink != null) {
            currentLink.display();
            currentLink = currentLink.next;
        }
    }
}
