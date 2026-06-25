package com.jobmatchprox.dsa.tree;

import com.jobmatchprox.model.Candidate;

/**
 * Binary Search Tree (BST) implementation mapping Candidate ID to Candidate.
 * 
 * --- Time Complexity ---
 * - Insert: Average O(log N), Worst O(N) (when tree becomes unbalanced/skewed).
 * - Delete: Average O(log N), Worst O(N).
 * - Search: Average O(log N), Worst O(N).
 * - Traversal: O(N) (visits all nodes).
 * - Height: O(N) (visits all nodes to compute max depth).
 * 
 * --- Why Algorithm is Used ---
 * BST allows dynamic storage of candidates sorted by their ID, enabling efficient
 * search, insertion, and deletion relative to a linear list. However, it can
 * degenerate into a linear chain (O(N)) if candidates are inserted in sorted order,
 * which motivates the use of self-balancing trees like AVL Tree.
 */
public class BinarySearchTree {

    public static class BSTNode {
        public int key;
        public Candidate value;
        public BSTNode left;
        public BSTNode right;

        public BSTNode(Candidate candidate) {
            this.key = candidate.getId();
            this.value = candidate;
        }
    }

    private BSTNode root;

    public BinarySearchTree() {
        this.root = null;
    }

    /**
     * Inserts a candidate into the BST.
     * Time Complexity: Average O(log N), Worst O(N)
     */
    public void insert(Candidate candidate) {
        if (candidate == null) {
            throw new IllegalArgumentException("Candidate cannot be null.");
        }
        root = insertRecursive(root, candidate);
    }

    private BSTNode insertRecursive(BSTNode current, Candidate candidate) {
        if (current == null) {
            return new BSTNode(candidate);
        }

        if (candidate.getId() < current.key) {
            current.left = insertRecursive(current.left, candidate);
        } else if (candidate.getId() > current.key) {
            current.right = insertRecursive(current.right, candidate);
        } else {
            // Duplicate IDs are not allowed in this tree; update the value.
            current.value = candidate;
        }
        return current;
    }

    /**
     * Searches for a candidate by ID.
     * Time Complexity: Average O(log N), Worst O(N)
     */
    public Candidate search(int candidateId) {
        BSTNode result = searchRecursive(root, candidateId);
        return result != null ? result.value : null;
    }

    private BSTNode searchRecursive(BSTNode current, int candidateId) {
        if (current == null || current.key == candidateId) {
            return current;
        }

        if (candidateId < current.key) {
            return searchRecursive(current.left, candidateId);
        }
        return searchRecursive(current.right, candidateId);
    }

    /**
     * Deletes a candidate by ID.
     * Time Complexity: Average O(log N), Worst O(N)
     */
    public void delete(int candidateId) {
        root = deleteRecursive(root, candidateId);
    }

    private BSTNode deleteRecursive(BSTNode current, int candidateId) {
        if (current == null) {
            return null;
        }

        if (candidateId < current.key) {
            current.left = deleteRecursive(current.left, candidateId);
        } else if (candidateId > current.key) {
            current.right = deleteRecursive(current.right, candidateId);
        } else {
            // Node to delete found

            // Case 1: No children or only one child
            if (current.left == null) {
                return current.right;
            } else if (current.right == null) {
                return current.left;
            }

            // Case 2: Node with two children. Get the inorder successor (smallest in the right subtree)
            current.key = minValue(current.right);
            current.value = search(current.key);

            // Delete the inorder successor
            current.right = deleteRecursive(current.right, current.key);
        }
        return current;
    }

    private int minValue(BSTNode node) {
        int minv = node.key;
        while (node.left != null) {
            minv = node.left.key;
            node = node.left;
        }
        return minv;
    }

    /**
     * Calculates the height of the tree.
     * Time Complexity: O(N)
     */
    public int height() {
        return calculateHeight(root);
    }

    private int calculateHeight(BSTNode node) {
        if (node == null) {
            return -1; // Height of empty tree is -1 (or 0 depending on convention; -1 indicates edge count)
        }
        return 1 + Math.max(calculateHeight(node.left), calculateHeight(node.right));
    }

    // Traversal Methods: O(N) Time Complexity

    public void inorder() {
        inorderRecursive(root);
        System.out.println();
    }

    private void inorderRecursive(BSTNode node) {
        if (node != null) {
            inorderRecursive(node.left);
            System.out.print(node.key + " ");
            inorderRecursive(node.right);
        }
    }

    public void preorder() {
        preorderRecursive(root);
        System.out.println();
    }

    private void preorderRecursive(BSTNode node) {
        if (node != null) {
            System.out.print(node.key + " ");
            preorderRecursive(node.left);
            preorderRecursive(node.right);
        }
    }

    public void postorder() {
        postorderRecursive(root);
        System.out.println();
    }

    private void postorderRecursive(BSTNode node) {
        if (node != null) {
            postorderRecursive(node.left);
            postorderRecursive(node.right);
            System.out.print(node.key + " ");
        }
    }

    /**
     * Displays tree structure in ASCII format.
     */
    public void displayTree() {
        if (root == null) {
            System.out.println("Tree is empty.");
            return;
        }
        printTreeRecursive(root, "", true);
    }

    private void printTreeRecursive(BSTNode node, String prefix, boolean isTail) {
        if (node == null) return;
        
        printTreeRecursive(node.right, prefix + (isTail ? "|   " : "    "), false);
        System.out.println(prefix + "+-- " + node.key + " (" + node.value.getName() + ")");
        printTreeRecursive(node.left, prefix + (isTail ? "    " : "|   "), true);
    }

    public BSTNode getRoot() {
        return root;
    }
}
