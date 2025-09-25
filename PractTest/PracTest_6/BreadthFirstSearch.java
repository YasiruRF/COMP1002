public class BreadthFirstSearch {

    public static DSALinkedList search(DSAGraph graph) {
        DSALinkedList traversal = new DSALinkedList();
        DSAQueue queue = new DSAQueue();

        clearAllVisited(graph);

        DSAGraphNode startVertex = getFirstVertexAlphabetically(graph);
        if (startVertex != null) {
            startVertex.setVisited();
            queue.enqueue(startVertex);

            while (!queue.isEmpty()) {
                DSAGraphNode v = (DSAGraphNode) queue.dequeue();

                DSALinkedList adjacent = v.getAdjacent();
                DSALinkedList sortedAdj = getSortedAdjacent(adjacent);
                Object[] adjArray = sortedAdj.toArray();

                for (int i = 0; i < adjArray.length; i++) {
                    DSAGraphNode w = (DSAGraphNode) adjArray[i];
                    if (!w.getVisited()) {
                        traversal.insertLast(v.getLabel());
                        traversal.insertLast(w.getLabel());
                        w.setVisited();
                        queue.enqueue(w);
                    }
                }
            }
        }

        return traversal;
    }

    private static void clearAllVisited(DSAGraph graph) {
        DSALinkedList vertices = graph.getVertices();
        Object[] vertexArray = vertices.toArray();
        for (int i = 0; i < vertexArray.length; i++) {
            DSAGraphNode node = (DSAGraphNode) vertexArray[i];
            node.clearVisited();
        }
    }

    private static DSAGraphNode getFirstVertexAlphabetically(DSAGraph graph) {
        DSALinkedList vertices = graph.getVertices();
        DSALinkedList sortedVertices = getSortedVertices(vertices);
        if (!sortedVertices.isEmpty()) {
            return (DSAGraphNode) sortedVertices.peekFirst();
        }
        return null;
    }

    private static DSALinkedList getSortedVertices(DSALinkedList vertices) {
        DSALinkedList sorted = new DSALinkedList();

        Object[] vertexArray = vertices.toArray();
        for (int i = 0; i < vertexArray.length; i++) {
            DSAGraphNode current = (DSAGraphNode) vertexArray[i];
            insertSorted(sorted, current);
        }

        return sorted;
    }

    /**
     * Sort adjacent vertices alphabetically by label
     */
    private static DSALinkedList getSortedAdjacent(DSALinkedList adjacent) {
        DSALinkedList sorted = new DSALinkedList();

        Object[] adjArray = adjacent.toArray();
        for (int i = 0; i < adjArray.length; i++) {
            DSAGraphNode current = (DSAGraphNode) adjArray[i];
            insertSorted(sorted, current);
        }

        return sorted;
    }

    /**
     * Insert vertex into sorted list maintaining alphabetical order
     */
    private static void insertSorted(DSALinkedList list, DSAGraphNode node) {
        if (list.isEmpty()) {
            list.insertFirst(node);
        } else {
            boolean inserted = false;
            Object[] listArray = list.toArray();

            for (int i = 0; i < listArray.length; i++) {
                DSAGraphNode current = (DSAGraphNode) listArray[i];
                if (node.getLabel().compareTo(current.getLabel()) < 0) {
                    list.insertAt(i, node);
                    inserted = true;
                    break;
                }
            }

            if (!inserted) {
                list.insertLast(node);
            }
        }
    }
}