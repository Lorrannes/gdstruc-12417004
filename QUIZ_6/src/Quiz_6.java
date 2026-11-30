class Node {
    private int data;
    private Node leftChild;
    private Node rightChild;

    public Node(int data) {
        this.data = data;
    }

    public int getData() {
        return data;
    }

    public void setData(int data) {
        this.data = data;
    }

    public Node getLeftChild() {
        return leftChild;
    }

    public void setLeftChild(Node leftChild) {
        this.leftChild = leftChild;
    }

    public Node getRightChild() {
        return rightChild;
    }

    public void setRightChild(Node rightChild) {
        this.rightChild = rightChild;
    }

    public void insert(int value) {
        if (value == data) {
            return;
        }

        if (value < data) {
            if (leftChild == null) {
                leftChild = new Node(value);
            } else {
                leftChild.insert(value);
            }
        } else {
            if (rightChild == null) {
                rightChild = new Node(value);
            } else {
                rightChild.insert(value);
            }
        }
    }

    public Node get(int value) {
        if (value == data) {
            return this;
        }

        if (value < data) {
            if (leftChild != null) {
                return leftChild.get(value);
            }
        } else {
            if (rightChild != null) {
                return rightChild.get(value);
            }
        }

        return null;
    }

    public Node getMin() {
        if (leftChild == null) {
            return this;
        } else {
            return leftChild.getMin();
        }
    }

    public Node getMax() {
        if (rightChild == null) {
            return this;
        } else {
            return rightChild.getMax();
        }
    }

    public void traverseInOrder() {
        if (leftChild != null) leftChild.traverseInOrder();
        System.out.print(data + " ");
        if (rightChild != null) {
            rightChild.traverseInOrder();
        }
    }

    public void traverseInOrderDescending() {
        if (rightChild != null) {
            rightChild.traverseInOrderDescending();
        }
        System.out.print(data + " ");
        if (leftChild != null) {
            leftChild.traverseInOrderDescending();
        }
    }

    @Override
    public String toString() {
        return "Node data=" + data;
    }
}

class Tree {
    private Node root;

    public void insert(int value) {
        if (root == null) {
            root = new Node(value);
        } else {
            root.insert(value);
        }
    }

    public Node get(int value) {
        if (root != null) {
            return root.get(value);
        }
        return null;
    }

    public Node getMin() {
        if (root != null) {
            return root.getMin();
        }
        return null;
    }

    public Node getMax() {
        if (root != null) {
            return root.getMax();
        }
        return null;
    }

    public void traverseInOrder() {
        if (root != null) {
            root.traverseInOrder();
        }
        System.out.println();
    }

    public void traverseInOrderDescending() {
        if (root != null) {
            root.traverseInOrderDescending();
        }
        System.out.println();
    }
}

public class Quiz_6 {
    public static void main(String[] args) {
        Tree tree = new Tree();

        System.out.println("=== Inserting values into the tree ===");
        tree.insert(25);
        tree.insert(17);
        tree.insert(29);
        tree.insert(10);
        tree.insert(16);
        tree.insert(-5);
        tree.insert(60);
        tree.insert(55);

        System.out.println("\n=== Testing traverseInOrder() ===");
        System.out.print("In-order traversal: ");
        tree.traverseInOrder();

        System.out.println("\n=== Testing getMin() ===");
        Node minNode = tree.getMin();
        System.out.println("Minimum value: " + (minNode != null ? minNode.getData() : "Tree is empty"));

        System.out.println("\n=== Testing getMax() ===");
        Node maxNode = tree.getMax();
        System.out.println("Maximum value: " + (maxNode != null ? maxNode.getData() : "Tree is empty"));

        System.out.println("\n=== Testing traverseInOrderDescending() ===");
        System.out.print("In-order descending traversal: ");
        tree.traverseInOrderDescending();

        System.out.println("\n=== Testing get() function ===");
        System.out.println("Getting value 16: " + tree.get(16));
        System.out.println("Getting value 29: " + tree.get(29));
        System.out.println("Getting value 100 (not in tree): " + tree.get(100));

        System.out.println("\n=== Adding more values and testing again ===");
        tree.insert(100);
        tree.insert(1);
        tree.insert(75);

        System.out.print("In-order traversal after adding: ");
        tree.traverseInOrder();

        System.out.println("New minimum: " + tree.getMin().getData());
        System.out.println("New maximum: " + tree.getMax().getData());

        System.out.print("New in-order descending traversal: ");
        tree.traverseInOrderDescending();
    }
}