import java.util.NoSuchElementException;
import java.util.ArrayList;
import java.util.List;

public class BinarySearchTree {
    private class TreeNode {
        private String m_key;
        private Object m_value;
        private TreeNode m_leftChild;
        private TreeNode m_rightChild;

        public TreeNode(String inKey, Object inVal) {
            if (inKey == null)
                throw new IllegalArgumentException("Key cannot be null");
            m_key = inKey;
            m_value = inVal;
            m_rightChild = null;
            m_leftChild = null;
        }

        public String getKey() {
            return m_key;
        }

        public Object getValue() {
            return m_value;
        }

        public TreeNode getLeft() {
            return m_leftChild;
        }

        public void setLeft(TreeNode newLeft) {
            m_leftChild = newLeft;
        }

        public TreeNode getRight() {
            return m_rightChild;
        }

        public void setRight(TreeNode newRight) {
            m_rightChild = newRight;
        }
    }

    private TreeNode m_root;

    public BinarySearchTree() {
        m_root = null;
    }

    // Tree Find
    public Object find(String key) {
        if (key == null)
            throw new IllegalArgumentException("Key cannot be null");
        return findRec(key, m_root);
    }

    private Object findRec(String key, TreeNode currNode) {
        Object value = null;

        if (currNode == null)
            throw new NoSuchElementException("Key " + key + " not found");

        else if (key.compareTo(currNode.getKey()) == 0)
            value = currNode.getValue();

        else if (key.compareTo(currNode.getKey()) < 0)
            value = findRec(key, currNode.getLeft());

        else
            value = findRec(key, currNode.getRight());

        return value;
    }

    // Tree Insert
    public void insert(String key, Object value) {
        if (key == null)
            throw new IllegalArgumentException("Key cannot be null");
        m_root = insertRec(key, value, m_root);
    }

    private TreeNode insertRec(String key, Object data, TreeNode curNode) {
        TreeNode updateNode = curNode;

        if (curNode == null) {
            TreeNode newNode = new TreeNode(key, data);
            updateNode = newNode;
        } else if (key.equals(curNode.getKey())) {
            return curNode;
        } else if (key.compareTo(curNode.getKey()) < 0) {
            curNode.setLeft(insertRec(key, data, curNode.getLeft()));
        } else {
            curNode.setRight(insertRec(key, data, curNode.getRight()));
        }

        return updateNode;
    }

    public void delete(String key) {
        if (key == null)
            throw new IllegalArgumentException("Key cannot be null");
        m_root = deleteRec(key, m_root);
    }

    private TreeNode deleteRec(String key, TreeNode curNode) {
        if (curNode == null)
            throw new NoSuchElementException("Key " + key + " not found");

        if (key.compareTo(curNode.getKey()) < 0) {
            curNode.setLeft(deleteRec(key, curNode.getLeft()));
        } else if (key.compareTo(curNode.getKey()) > 0) {
            curNode.setRight(deleteRec(key, curNode.getRight()));
        } else {
            // Node to delete found
            if (curNode.getLeft() == null && curNode.getRight() == null) {
                // Case 1: No children
                return null;
            } else if (curNode.getLeft() == null) {
                // Case 2: Only right child
                return curNode.getRight();
            } else if (curNode.getRight() == null) {
                // Case 2: Only left child
                return curNode.getLeft();
            } else {
                // Case 3: Two children
                String successorKey = minRec(curNode.getRight());
                Object successorValue = findRec(successorKey, curNode.getRight());

                // Create new node with successor's data but keep current structure
                TreeNode leftChild = curNode.getLeft();
                TreeNode rightChild = deleteRec(successorKey, curNode.getRight());

                TreeNode newNode = new TreeNode(successorKey, successorValue);
                newNode.setLeft(leftChild);
                newNode.setRight(rightChild);

                return newNode;
            }
        }
        return curNode;
    }

    public void display() {
        if (m_root == null) {
            System.out.println("Tree is empty");
        } else {
            displayRec(m_root);
        }
    }

    private void displayRec(TreeNode curNode) {
        if (curNode != null) {
            displayRec(curNode.getLeft());
            System.out.println("Key: " + curNode.getKey() + ", Value: " + curNode.getValue());
            displayRec(curNode.getRight());
        }
    }

    // Tree Height
    public int height() {
        return heightRec(m_root);
    }

    public int heightRec(TreeNode curNode) {
        int htSoFar, iLeftHt, iRightHt;
        if (curNode == null)
            htSoFar = -1;
        else {

            iLeftHt = heightRec(curNode.getLeft());
            iRightHt = heightRec(curNode.getRight());
            if (iLeftHt > iRightHt)
                htSoFar = iLeftHt + 1;
            else
                htSoFar = iRightHt + 1;
        }
        return htSoFar;
    }

    // Tree Traversals
    public List<String> inorder() {
        List<String> result = new ArrayList<>();
        inorderRec(m_root, result);
        return result;
    }

    private void inorderRec(TreeNode curNode, List<String> result) {
        if (curNode != null) {
            inorderRec(curNode.getLeft(), result);
            result.add(curNode.getKey());
            inorderRec(curNode.getRight(), result);
        }
    }

    public List<String> preorder() {
        List<String> result = new ArrayList<>();
        preorderRec(m_root, result);
        return result;
    }

    private void preorderRec(TreeNode curNode, List<String> result) {
        if (curNode != null) {
            result.add(curNode.getKey());
            preorderRec(curNode.getLeft(), result);
            preorderRec(curNode.getRight(), result);
        }
    }

    public List<String> postorder() {
        List<String> result = new ArrayList<>();
        postorderRec(m_root, result);
        return result;
    }

    private void postorderRec(TreeNode curNode, List<String> result) {
        if (curNode != null) {
            postorderRec(curNode.getLeft(), result);
            postorderRec(curNode.getRight(), result);
            result.add(curNode.getKey());
        }
    }

    // Tree Min
    public String minRec(TreeNode curNode) {
        String minKey;
        if (curNode.getLeft() != null)
            minKey = minRec(curNode.getLeft());
        else
            minKey = curNode.getKey();
        return minKey;
    }

    // Tree Max
    public String maxRec(TreeNode curNode) {
        String maxKey;
        if (curNode.getRight() != null)
            maxKey = maxRec(curNode.getRight());
        else
            maxKey = curNode.getKey();
        return maxKey;
    }

}