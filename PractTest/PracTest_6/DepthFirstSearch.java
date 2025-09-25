public class DepthFirstSearch {

    /**
     * Performs depth-first search on the given graph
     * Returns a list of traversal edges in the format: [from, to, from, to, ...]
     */
    public static DSALinkedList search(DSAGraph graph) {
        DSALinkedList traversal = new DSALinkedList();
        DSAStack stack = new DSAStack();

        clearAllVisited(graph);

        DSAGraphNode startVertex = getFirstVertexAlphabetically(graph);
        if (startVertex != null) {
            DSAGraphNode v = startVertex;
            v.setVisited();
            stack.push(v);

            while (!stack.isEmpty()) {
                DSAGraphNode w = getNextUnvisitedAdjacent(v);
                if (w != null) {
                    traversal.insertLast(v.getLabel());
                    traversal.insertLast(w.getLabel());
                    w.setVisited();
                    stack.push(w);
                    v = w;
                } else {
                    v = (DSAGraphNode) stack.pop();
                }
            }
        }

        return traversal;
    }

    /**
     * Clear visited flag for all vertices in the graph
     */
    private static void clearAllVisited(DSAGraph graph) {
        DSALinkedList vertices = graph.getVertices();
        Object[] vertexArray = vertices.toArray();
        for (int i = 0; i < vertexArray.length; i++) {
            DSAGraphNode node = (DSAGraphNode) vertexArray[i];
            node.clearVisited();
        }
    }

    /**
     * Get the first vertex in alphabetical order
     */
    private static DSAGraphNode getFirstVertexAlphabetically(DSAGraph graph) {
        DSALinkedList vertices = graph.getVertices();
        DSALinkedList sortedVertices = getSortedVertices(vertices);
        if (!sortedVertices.isEmpty()) {
            return (DSAGraphNode) sortedVertices.peekFirst();
        }
        return null;
    }

    /**
     * Get the next unvisited adjacent vertex in alphabetical order
     */
    private static DSAGraphNode getNextUnvisitedAdjacent(DSAGraphNode vertex) {
        DSALinkedList adjacent = vertex.getAdjacent();
        DSALinkedList sortedAdj = getSortedAdjacent(adjacent);
        Object[] adjArray = sortedAdj.toArray();

        for (int i = 0; i < adjArray.length; i++) {
            DSAGraphNode node = (DSAGraphNode) adjArray[i];
            if (!node.getVisited()) {
                return node;
            }
        }
        return null;
    }

    /**
     * Sort vertices alphabetically by label
     */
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