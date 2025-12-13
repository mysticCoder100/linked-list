public class Link {
    public final int iData;
    public final double dData;
    public Link next;

    public Link(int iData, double dData) {
        this.iData = iData;
        this.dData = dData;
    }

    public void display() {
        System.out.println("{ "+ iData +": "+ dData+ " }");
    }
}
