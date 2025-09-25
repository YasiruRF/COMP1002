public class DSAGraphNode {
    private String label;
    private Object value;
    private DSALinkedList links;
    private boolean visited;

    public DSAGraphNode(String inLabel, Object inValue) {
        label = inLabel;
        value = inValue;
        links = new DSALinkedList();
        visited = false;
    }

    public String getLabel() {
        return label;
    }

    public Object getValue() {
        return value;
    }

    public DSALinkedList getAdjacent() {
        return links;
    }

    public void addEdge(DSAGraphNode vertex) {
        links.insertLast(vertex);
    }

    public void setVisited() {
        visited = true;
    }

    public void clearVisited() {
        visited = false;
    }

    public boolean getVisited() {
        return visited;
    }

    public String toString() {
        return label + " (" + value + ")";
    }
}