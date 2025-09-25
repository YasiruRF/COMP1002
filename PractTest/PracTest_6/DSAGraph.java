public class DSAGraph {
    private DSALinkedList vertices;

    public DSAGraph() {
        vertices = new DSALinkedList();
    }

    public void addVertex(String label, Object value) {
        if (!hasVertex(label)) {
            DSAGraphNode newNode = new DSAGraphNode(label, value);
            vertices.insertLast(newNode);
        }
    }

    public void addEdge(String label1, String label2) {
        DSAGraphNode vertex1 = getVertex(label1);
        DSAGraphNode vertex2 = getVertex(label2);

        if (vertex1 != null && vertex2 != null) {
            vertex1.addEdge(vertex2);
            vertex2.addEdge(vertex1); // For undirected graph
        }
    }

    public boolean hasVertex(String label) {
        return getVertex(label) != null;
    }

    public DSAGraphNode getVertex(String label) {
        Object[] vertexArray = vertices.toArray();
        for (int i = 0; i < vertexArray.length; i++) {
            DSAGraphNode node = (DSAGraphNode) vertexArray[i];
            if (node.getLabel().equals(label)) {
                return node;
            }
        }
        return null;
    }

    public int getVertexCount() {
        return vertices.getCount();
    }

    public int getEdgeCount() {
        int edgeCount = 0;
        Object[] vertexArray = vertices.toArray();
        for (int i = 0; i < vertexArray.length; i++) {
            DSAGraphNode node = (DSAGraphNode) vertexArray[i];
            edgeCount += node.getAdjacent().getCount();
        }
        return edgeCount / 2; // For undirected graph
    }

    public boolean isAdjacent(String label1, String label2) {
        DSAGraphNode vertex1 = getVertex(label1);
        if (vertex1 != null) {
            DSALinkedList adjacent = vertex1.getAdjacent();
            Object[] adjArray = adjacent.toArray();
            for (int i = 0; i < adjArray.length; i++) {
                DSAGraphNode node = (DSAGraphNode) adjArray[i];
                if (node.getLabel().equals(label2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public DSALinkedList getAdjacent(String label) {
        DSAGraphNode vertex = getVertex(label);
        if (vertex != null) {
            return vertex.getAdjacent();
        }
        return new DSALinkedList();
    }

    public void displayAsList() {
        Object[] vertexArray = vertices.toArray();
        for (int i = 0; i < vertexArray.length; i++) {
            DSAGraphNode node = (DSAGraphNode) vertexArray[i];
            System.out.print(node.getLabel() + ": ");

            DSALinkedList adjacent = node.getAdjacent();
            Object[] adjArray = adjacent.toArray();
            for (int j = 0; j < adjArray.length; j++) {
                if (j > 0) {
                    System.out.print(", ");
                }
                DSAGraphNode adjNode = (DSAGraphNode) adjArray[j];
                System.out.print(adjNode.getLabel());
            }
            System.out.println();
        }
    }

    public void displayAsMatrix() {
        DSALinkedList sortedVertices = getSortedVertices();
        Object[] sortedArray = sortedVertices.toArray();

        // Print header
        System.out.print("   ");
        for (int i = 0; i < sortedArray.length; i++) {
            DSAGraphNode node = (DSAGraphNode) sortedArray[i];
            System.out.print(node.getLabel() + " ");
        }
        System.out.println();

        // Print matrix
        for (int i = 0; i < sortedArray.length; i++) {
            DSAGraphNode rowNode = (DSAGraphNode) sortedArray[i];
            System.out.print(rowNode.getLabel() + "  ");

            for (int j = 0; j < sortedArray.length; j++) {
                DSAGraphNode colNode = (DSAGraphNode) sortedArray[j];
                if (isAdjacent(rowNode.getLabel(), colNode.getLabel())) {
                    System.out.print("1 ");
                } else {
                    System.out.print("0 ");
                }
            }
            System.out.println();
        }
    }

    public DSALinkedList getVertices() {
        return vertices;
    }

    public DSALinkedList breadthFirstSearch() {
        return BreadthFirstSearch.search(this);
    }

    public DSALinkedList depthFirstSearch() {
        return DepthFirstSearch.search(this);
    }

    private DSALinkedList getSortedVertices() {
        DSALinkedList sorted = new DSALinkedList();

        Object[] vertexArray = vertices.toArray();
        for (int i = 0; i < vertexArray.length; i++) {
            DSAGraphNode current = (DSAGraphNode) vertexArray[i];
            insertSorted(sorted, current);
        }

        return sorted;
    }

    private void insertSorted(DSALinkedList list, DSAGraphNode node) {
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

    public void deleteVertex(String label) {
        DSAGraphNode vertexToDelete = getVertex(label);
        if (vertexToDelete != null) {
            // Remove all edges to this vertex from other vertices
            Object[] vertexArray = vertices.toArray();
            for (int i = 0; i < vertexArray.length; i++) {
                DSAGraphNode node = (DSAGraphNode) vertexArray[i];
                node.getAdjacent().remove(vertexToDelete);
            }

            // Remove the vertex from vertices list
            vertices.remove(vertexToDelete);
        }
    }

    public void deleteEdge(String label1, String label2) {
        DSAGraphNode vertex1 = getVertex(label1);
        DSAGraphNode vertex2 = getVertex(label2);

        if (vertex1 != null && vertex2 != null) {
            vertex1.getAdjacent().remove(vertex2);
            vertex2.getAdjacent().remove(vertex1);
        }
    }
}