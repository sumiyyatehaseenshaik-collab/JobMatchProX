package com.jobmatchprox.dsa.tree;

import com.jobmatchprox.model.Candidate;

/**
 * Test Runner verifying BinarySearchTree and AVLTree features.
 */
public class TreeTestRunner {

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("     TREES MODULE TEST RUNNER - JOBMATCH PRO X    ");
        System.out.println("==================================================\n");

        // 1. Create Sample Candidates with unsorted IDs to test tree structures
        Candidate c1 = new Candidate(105, "Edward Stark", 5, "Immediate");
        Candidate c2 = new Candidate(102, "Arya Stark", 2, "Immediate");
        Candidate c3 = new Candidate(108, "Jon Snow", 7, "Immediate");
        Candidate c4 = new Candidate(101, "Sansa Stark", 3, "2 Weeks Notice");
        Candidate c5 = new Candidate(103, "Bran Stark", 1, "Immediate");
        Candidate c6 = new Candidate(106, "Robb Stark", 6, "1 Month Notice");
        Candidate c7 = new Candidate(109, "Tyrion Lannister", 10, "Immediate");

        // ==========================================
        // BINARY SEARCH TREE TESTS
        // ==========================================
        System.out.println("--------------------------------------------------");
        System.out.println("            BINARY SEARCH TREE TESTS              ");
        System.out.println("--------------------------------------------------");
        BinarySearchTree bst = new BinarySearchTree();

        System.out.println("Inserting candidates: 105, 102, 108, 101, 103, 106, 109...");
        bst.insert(c1);
        bst.insert(c2);
        bst.insert(c3);
        bst.insert(c4);
        bst.insert(c5);
        bst.insert(c6);
        bst.insert(c7);

        System.out.println("\nCalculated Height of BST: " + bst.height());

        System.out.println("\nIn-order Traversal (should be sorted by ID):");
        bst.inorder();

        System.out.println("Pre-order Traversal:");
        bst.preorder();

        System.out.println("Post-order Traversal:");
        bst.postorder();

        System.out.println("\nASCII Visual Representation of BST:");
        bst.displayTree();

        System.out.println("\nSearching for Candidate with ID 108:");
        Candidate foundBst = bst.search(108);
        System.out.println(foundBst != null ? "Found: " + foundBst : "Not Found!");

        System.out.println("\nSearching for non-existent Candidate (ID 999):");
        Candidate notFoundBst = bst.search(999);
        System.out.println(notFoundBst != null ? "Found: " + notFoundBst : "Not Found (Correct)!");

        System.out.println("\nDeleting Candidate with ID 102 (node with two children 101 and 103):");
        bst.delete(102);
        System.out.println("BST after deletion:");
        bst.displayTree();

        // ==========================================
        // AVL TREE TESTS
        // ==========================================
        System.out.println("\n--------------------------------------------------");
        System.out.println("                  AVL TREE TESTS                  ");
        System.out.println("--------------------------------------------------");
        AVLTree avl = new AVLTree();

        System.out.println("Inserting candidates in sorted order to test self-balancing: 101, 102, 103, 105, 106, 108, 109...");
        // Inserting in sorted order causes a normal BST to degenerate into O(N) linear list.
        // AVL tree must balance itself to maintain O(log N) height.
        avl.insert(c4); // 101
        avl.insert(c2); // 102
        avl.insert(c5); // 103
        avl.insert(c1); // 105
        avl.insert(c6); // 106
        avl.insert(c3); // 108
        avl.insert(c7); // 109

        System.out.println("\nCalculated Height of AVL Tree: " + avl.height());

        System.out.println("\nIn-order Traversal (should be sorted):");
        avl.inorder();

        System.out.println("Pre-order Traversal (shows balance structure):");
        avl.preorder();

        System.out.println("\nASCII Visual Representation of AVL Tree (Note balanced structure):");
        avl.displayTree();

        System.out.println("\nSearching for Candidate with ID 106 in AVL:");
        Candidate foundAvl = avl.search(106);
        System.out.println(foundAvl != null ? "Found: " + foundAvl : "Not Found!");

        System.out.println("\nDeleting Candidate with ID 105 (triggers rotations to maintain balance):");
        avl.delete(105);
        System.out.println("AVL Tree after deletion of 105:");
        avl.displayTree();
        System.out.println("New Height of AVL Tree: " + avl.height());

        System.out.println("\n==================================================");
        System.out.println("            TREES MODULE TESTING COMPLETE         ");
        System.out.println("==================================================");
    }
}
