package com.jobmatchprox.dsa.tree;

import com.jobmatchprox.model.Candidate;

/**
 * AVL Tree (Self-Balancing Binary Search Tree) mapping Candidate ID to Candidate.
 * 
 * --- Time Complexity ---
 * - Insert: Guaranteed O(log N) in average and worst case.
 * - Delete: Guaranteed O(log N) in average and worst case.
 * - Search: Guaranteed O(log N) in average and worst case.
 * - Traversal: O(N).
 * - Height: O(1) read (stored in node), calculation from root is O(N) or O(1).
 * 
 * --- Why Algorithm is Used ---
 * AVL Tree balances itself automatically during insertion and deletion. It maintains
 * a maximum height difference of 1 between the left and right subtrees of any node.
 * This guarantees O(log N) operations in the worst case (unlike normal BSTs which
 * can degenerate into O(N) lists when elements are inserted in sorted order).
 */
public class AVLTree {

    public static class AVLNode {
        public int key;
        public Candidate value;
        public int height;
        public AVLNode left;
        public AVLNode right;

        public AVLNode(Candidate candidate) {
            this.key = candidate.getId();
            this.value = candidate;
            this.height = 0; // leaf height is 0
        }
    }

    private AVLNode root;

    public AVLTree() {
        this.root = null;
    }

    /**
     * Gets height of a node safely.
     */
    private int height(AVLNode node) {
        return node == null ? -1 : node.height;
    }

    /**
     * Updates the height of a node based on its children.
     */
    private void updateHeight(AVLNode node) {
        if (node != null) {
            node.height = 1 + Math.max(height(node.left), height(node.right));
        }
    }

    /**
     * Gets the balance factor of a node.
     */
    private int getBalance(AVLNode node) {
        return node == null ? 0 : height(node.left) - height(node.right);
    }

    /**
     * Performs a right rotation.
     */
    private AVLNode rightRotate(AVLNode y) {
        AVLNode x = y.left;
        AVLNode T2 = x.right;

        // Perform rotation
        x.right = y;
        y.left = T2;

        // Update heights
        updateHeight(y);
        updateHeight(x);

        // Return new root
        return x;
    }

    /**
     * Performs a left rotation.
     */
    private AVLNode leftRotate(AVLNode x) {
        AVLNode y = x.right;
        AVLNode T2 = y.left;

        // Perform rotation
        y.left = x;
        x.right = T2;

        // Update heights
        updateHeight(x);
        updateHeight(y);

        // Return new root
        return y;
    }

    /**
     * Inserts a candidate into the AVL tree and rebalances.
     * Time Complexity: O(log N)
     */
    public void insert(Candidate candidate) {
        if (candidate == null) {
            throw new IllegalArgumentException("Candidate cannot be null.");
        }
        root = insertRecursive(root, candidate);
    }

    private AVLNode insertRecursive(AVLNode node, Candidate candidate) {
        // 1. Standard BST insertion
        if (node == null) {
            return new AVLNode(candidate);
        }

        if (candidate.getId() < node.key) {
            node.left = insertRecursive(node.left, candidate);
        } else if (candidate.getId() > node.key) {
            node.right = insertRecursive(node.right, candidate);
        } else {
            // Update node
            node.value = candidate;
            return node;
        }

        // 2. Update height
        updateHeight(node);

        // 3. Rebalance node if unbalanced
        return rebalance(node);
    }

    private AVLNode rebalance(AVLNode node) {
        int balance = getBalance(node);

        // Left Left Case
        if (balance > 1 && getBalance(node.left) >= 0) {
            return rightRotate(node);
        }

        // Left Right Case
        if (balance > 1 && getBalance(node.left) < 0) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // Right Right Case
        if (balance < -1 && getBalance(node.right) <= 0) {
            return leftRotate(node);
        }

        // Right Left Case
        if (balance < -1 && getBalance(node.right) > 0) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    /**
     * Searches for a candidate by ID.
     * Time Complexity: O(log N)
     */
    public Candidate search(int candidateId) {
        AVLNode result = searchRecursive(root, candidateId);
        return result != null ? result.value : null;
    }

    private AVLNode searchRecursive(AVLNode current, int candidateId) {
        if (current == null || current.key == candidateId) {
            return current;
        }

        if (candidateId < current.key) {
            return searchRecursive(current.left, candidateId);
        }
        return searchRecursive(current.right, candidateId);
    }

    /**
     * Deletes a candidate by ID and rebalances the tree.
     * Time Complexity: O(log N)
     */
    public void delete(int candidateId) {
        root = deleteRecursive(root, candidateId);
    }

    private AVLNode deleteRecursive(AVLNode node, int candidateId) {
        if (node == null) {
            return null;
        }

        // 1. Perform standard BST delete
        if (candidateId < node.key) {
            node.left = deleteRecursive(node.left, candidateId);
        } else if (candidateId > node.key) {
            node.right = deleteRecursive(node.right, candidateId);
        } else {
            // Node to delete found

            // Case 1: One or no children
            if (node.left == null || node.right == null) {
                AVLNode temp = (node.left != null) ? node.left : node.right;
                if (temp == null) {
                    node = null; // No child case
                } else {
                    node = temp; // One child case
                }
            } else {
                // Case 2: Two children. Get inorder successor
                AVLNode temp = minValueNode(node.right);
                node.key = temp.key;
                node.value = temp.value;

                // Delete successor
                node.right = deleteRecursive(node.right, temp.key);
            }
        }

        if (node == null) {
            return null;
        }

        // 2. Update height
        updateHeight(node);

        // 3. Rebalance
        return rebalance(node);
    }

    private AVLNode minValueNode(AVLNode node) {
        AVLNode current = node;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }

    /**
     * Returns the height of the tree.
     * Time Complexity: O(1)
     */
    public int height() {
        return height(root);
    }

    // Traversal Methods

    public void inorder() {
        inorderRecursive(root);
        System.out.println();
    }

    private void inorderRecursive(AVLNode node) {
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

    private void preorderRecursive(AVLNode node) {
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

    private void postorderRecursive(AVLNode node) {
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

    private void printTreeRecursive(AVLNode node, String prefix, boolean isTail) {
        if (node == null) return;
        
        printTreeRecursive(node.right, prefix + (isTail ? "|   " : "    "), false);
        System.out.println(prefix + "+-- " + node.key + " (" + node.value.getName() + ")");
        printTreeRecursive(node.left, prefix + (isTail ? "    " : "|   "), true);
    }

    public AVLNode getRoot() {
        return root;
    }
}
