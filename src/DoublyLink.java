public class DoublyLink {
    public final int iData;
    public final double dData;
    public DoublyLink next;
    public DoublyLink prev;

    public DoublyLink(int iData, double dData) {
        this.iData = iData;
        this.dData = dData;
    }

    public void display() {
        System.out.println("{ " + iData + ": " + dData + " }");
    }
}
