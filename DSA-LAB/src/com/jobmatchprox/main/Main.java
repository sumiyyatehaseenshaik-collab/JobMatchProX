package com.jobmatchprox.main;

import com.jobmatchprox.candidate.CandidateRegistry;
import com.jobmatchprox.dsa.list.CustomLinkedList;
import com.jobmatchprox.dsa.graph.Graph;
import com.jobmatchprox.dsa.optimization.ActivitySelection;
import com.jobmatchprox.dsa.optimization.FractionalKnapsack;
import com.jobmatchprox.dsa.optimization.ZeroOneKnapsack;
import com.jobmatchprox.dsa.optimization.LIS;
import com.jobmatchprox.dsa.sort.MergeSort;
import com.jobmatchprox.dsa.sort.QuickSort;
import com.jobmatchprox.dsa.sort.HeapSort;
import com.jobmatchprox.dsa.sort.RadixSort;
import com.jobmatchprox.dsa.tree.AVLTree;
import com.jobmatchprox.dsa.tree.BinarySearchTree;
import com.jobmatchprox.dsa.tree.TreeTestRunner;
import com.jobmatchprox.job.JobRegistry;
import com.jobmatchprox.matching.MatchEngine;
import com.jobmatchprox.matching.MatchRecord;
import com.jobmatchprox.model.Candidate;
import com.jobmatchprox.model.Job;
import com.jobmatchprox.model.Skill;
import com.jobmatchprox.reports.ReportService;

import java.util.Scanner;


public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final CandidateRegistry candidateRegistry = new CandidateRegistry();
    private static final JobRegistry jobRegistry = new JobRegistry();
    private static final MatchEngine matchEngine = new MatchEngine();
    private static final ReportService reportService = new ReportService();

    private static int candidateIdCounter = 101;
    private static int jobIdCounter = 501;
    private static int skillIdCounter = 10;

    public static void main(String[] args) {
        seedInitialData();
        runMainMenuLoop();
        scanner.close();
    }

    
    private static void seedInitialData() {
        // Sample Candidates
        Candidate c1 = new Candidate(101, "Alice Smith", 5, "Immediate");
        c1.addSkill(new Skill(1, "Java"));
        c1.addSkill(new Skill(2, "SQL"));
        candidateRegistry.addCandidate(c1);

        Candidate c2 = new Candidate(102, "Bob Miller", 2, "2 Weeks Notice");
        c2.addSkill(new Skill(3, "Python"));
        c2.addSkill(new Skill(2, "SQL"));
        candidateRegistry.addCandidate(c2);

        Candidate c3 = new Candidate(103, "Charlie Davis", 8, "Immediate");
        c3.addSkill(new Skill(4, "AWS"));
        c3.addSkill(new Skill(5, "Docker"));
        candidateRegistry.addCandidate(c3);

        Candidate c4 = new Candidate(104, "Diana Prince", 12, "Immediate");
        c4.addSkill(new Skill(1, "Java"));
        c4.addSkill(new Skill(4, "AWS"));
        candidateRegistry.addCandidate(c4);

        // Sample Jobs
        Job j1 = new Job(501, "Senior Java Developer", "High", 4);
        j1.addRequiredSkill(new Skill(1, "Java"));
        j1.addRequiredSkill(new Skill(2, "SQL"));
        jobRegistry.addJob(j1);

        Job j2 = new Job(502, "Junior Data Analyst", "Medium", 1);
        j2.addRequiredSkill(new Skill(3, "Python"));
        j2.addRequiredSkill(new Skill(2, "SQL"));
        jobRegistry.addJob(j2);

        Job j3 = new Job(503, "Cloud Engineer", "High", 6);
        j3.addRequiredSkill(new Skill(4, "AWS"));
        j3.addRequiredSkill(new Skill(5, "Docker"));
        jobRegistry.addJob(j3);

        candidateIdCounter = 105;
        jobIdCounter = 504;
    }

    /**
     * Main control loop displaying the top-level menu.
     */
    private static void runMainMenuLoop() {
        boolean exit = false;
        while (!exit) {
            printBanner();
            System.out.println("  1. Candidate Profile Management");
            System.out.println("  2. Job Posting Management");
            System.out.println("  3. Trees Module Demonstration");
            System.out.println("  4. Graph Module Demonstration");
            System.out.println("  5. Sorting Module Demonstration");
            System.out.println("  6. Optimization Module Demonstration");
            System.out.println("  7. Reports & Matching");
            System.out.println("  8. Exit Application");
            System.out.println("==================================================");
            System.out.print("Select an option (1-8): ");

            int choice = readIntInput();

            switch (choice) {
                case 1:
                    handleCandidateMenu();
                    break;
                case 2:
                    handleJobMenu();
                    break;
                case 3:
                    handleTreeMenu();
                    break;
                case 4:
                    handleGraphMenu();
                    break;
                case 5:
                    handleSortingMenu();
                    break;
                case 6:
                    handleOptimizationMenu();
                    break;
                case 7:
                    handleReportsMenu();
                    break;
                case 8:
                    exit = true;
                    System.out.println("\n[SUCCESS] Exiting JobMatch Pro X system. Goodbye!");
                    break;
                default:
                    System.out.println("\n[ERROR] Invalid option. Please enter a number between 1 and 8.");
                    pressEnterToContinue();
            }
        }
    }

    // ==========================================
    // MODULE 1: CANDIDATE MANAGEMENT
    // ==========================================
    private static void handleCandidateMenu() {
        boolean back = false;
        while (!back) {
            printSubHeader("CANDIDATE PROFILE MANAGEMENT");
            System.out.println("  1. Register New Candidate");
            System.out.println("  2. List All Registered Candidates");
            System.out.println("  3. Back to Main Menu");
            System.out.println("--------------------------------------------------");
            System.out.print("Select an option (1-3): ");

            int choice = readIntInput();
            switch (choice) {
                case 1:
                    registerCandidate();
                    break;
                case 2:
                    listCandidates();
                    break;
                case 3:
                    back = true;
                    break;
                default:
                    System.out.println("[ERROR] Invalid choice. Select 1-3.");
                    pressEnterToContinue();
            }
        }
    }

    private static void registerCandidate() {
        System.out.println("\n--- Register Candidate ---");
        System.out.print("Enter Full Name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("[ERROR] Name cannot be empty.");
            return;
        }

        System.out.print("Enter Years of Experience: ");
        int exp = readIntInput();
        if (exp < 0) {
            System.out.println("[ERROR] Experience cannot be negative.");
            return;
        }

        System.out.print("Enter Availability (e.g. Immediate, 2 Weeks, 1 Month): ");
        String availability = scanner.nextLine().trim();

        Candidate candidate = new Candidate(candidateIdCounter++, name, exp, availability);

        System.out.print("Enter Skills (comma-separated, e.g. Java, SQL, AWS): ");
        String skillsStr = scanner.nextLine().trim();
        if (!skillsStr.isEmpty()) {
            String[] tokens = skillsStr.split(",");
            for (String token : tokens) {
                candidate.addSkill(new Skill(skillIdCounter++, token.trim()));
            }
        }

        candidateRegistry.addCandidate(candidate);
        System.out.println("\n[SUCCESS] Registered candidate with ID: " + candidate.getId());
        pressEnterToContinue();
    }

    private static void listCandidates() {
        System.out.println("\n--- Registered Candidates ---");
        CustomLinkedList<Candidate> list = candidateRegistry.getAllCandidates();
        if (list.isEmpty()) {
            System.out.println("No candidates registered.");
        } else {
            for (Candidate c : list) {
                System.out.println(c);
            }
        }
        pressEnterToContinue();
    }

    // ==========================================
    // MODULE 2: JOB MANAGEMENT
    // ==========================================
    private static void handleJobMenu() {
        boolean back = false;
        while (!back) {
            printSubHeader("JOB POSTING MANAGEMENT");
            System.out.println("  1. Create New Job Post");
            System.out.println("  2. List All Active Jobs");
            System.out.println("  3. Back to Main Menu");
            System.out.println("--------------------------------------------------");
            System.out.print("Select an option (1-3): ");

            int choice = readIntInput();
            switch (choice) {
                case 1:
                    createJobPosting();
                    break;
                case 2:
                    listJobs();
                    break;
                case 3:
                    back = true;
                    break;
                default:
                    System.out.println("[ERROR] Invalid choice. Select 1-3.");
                    pressEnterToContinue();
            }
        }
    }

    private static void createJobPosting() {
        System.out.println("\n--- Create Job Posting ---");
        System.out.print("Enter Job Title: ");
        String title = scanner.nextLine().trim();
        if (title.isEmpty()) {
            System.out.println("[ERROR] Job title cannot be empty.");
            return;
        }

        System.out.print("Enter Required Experience (years): ");
        int exp = readIntInput();
        if (exp < 0) {
            System.out.println("[ERROR] Experience cannot be negative.");
            return;
        }

        System.out.print("Enter Priority (High, Medium, Low): ");
        String priority = scanner.nextLine().trim();

        try {
            Job job = new Job(jobIdCounter++, title, priority, exp);

            System.out.print("Enter Required Skills (comma-separated): ");
            String skillsStr = scanner.nextLine().trim();
            if (!skillsStr.isEmpty()) {
                String[] tokens = skillsStr.split(",");
                for (String token : tokens) {
                    job.addRequiredSkill(new Skill(skillIdCounter++, token.trim()));
                }
            }

            jobRegistry.addJob(job);
            System.out.println("\n[SUCCESS] Created job posting with ID: " + job.getId());
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] Failed to create job: " + e.getMessage());
        }
        pressEnterToContinue();
    }

    private static void listJobs() {
        System.out.println("\n--- Active Job Postings ---");
        CustomLinkedList<Job> list = jobRegistry.getAllJobs();
        if (list.isEmpty()) {
            System.out.println("No job postings available.");
        } else {
            for (Job j : list) {
                System.out.println(j);
            }
        }
        pressEnterToContinue();
    }

    // ==========================================
    // MODULE 3: TREES DEMONSTRATION
    // ==========================================
    private static void handleTreeMenu() {
        boolean back = false;
        while (!back) {
            printSubHeader("TREES MODULE DEMONSTRATION");
            System.out.println("  1. Visualize Registered Candidates in Binary Search Tree (BST)");
            System.out.println("  2. Visualize Registered Candidates in Balanced AVL Tree");
            System.out.println("  3. Run Standard Trees Test Verification Suite");
            System.out.println("  4. Back to Main Menu");
            System.out.println("--------------------------------------------------");
            System.out.print("Select an option (1-4): ");

            int choice = readIntInput();
            switch (choice) {
                case 1:
                    visualizeBST();
                    break;
                case 2:
                    visualizeAVL();
                    break;
                case 3:
                    System.out.println("\nExecuting standard Tree Test suite...");
                    TreeTestRunner.main(null);
                    pressEnterToContinue();
                    break;
                case 4:
                    back = true;
                    break;
                default:
                    System.out.println("[ERROR] Invalid choice. Select 1-4.");
                    pressEnterToContinue();
            }
        }
    }

    private static void visualizeBST() {
        System.out.println("\n--- Candidates Binary Search Tree (BST) ---");
        CustomLinkedList<Candidate> candidates = candidateRegistry.getAllCandidates();
        if (candidates.isEmpty()) {
            System.out.println("No candidates registered. Please add candidates first.");
            pressEnterToContinue();
            return;
        }

        BinarySearchTree bst = new BinarySearchTree();
        for (Candidate c : candidates) {
            bst.insert(c);
        }

        System.out.println("Tree Height: " + bst.height());
        System.out.print("In-order (Sorted Key List): ");
        bst.inorder();
        System.out.println("\nASCII Tree Representation:");
        bst.displayTree();
        pressEnterToContinue();
    }

    private static void visualizeAVL() {
        System.out.println("\n--- Candidates Balanced AVL Tree ---");
        CustomLinkedList<Candidate> candidates = candidateRegistry.getAllCandidates();
        if (candidates.isEmpty()) {
            System.out.println("No candidates registered. Please add candidates first.");
            pressEnterToContinue();
            return;
        }

        AVLTree avl = new AVLTree();
        for (Candidate c : candidates) {
            avl.insert(c);
        }

        System.out.println("Balanced Height: " + avl.height());
        System.out.print("In-order (Sorted Key List): ");
        avl.inorder();
        System.out.println("\nASCII Balanced Tree Representation:");
        avl.displayTree();
        pressEnterToContinue();
    }

    // ==========================================
    // MODULE 4: GRAPH DEMONSTRATION
    // ==========================================
    private static void handleGraphMenu() {
        boolean back = false;
        while (!back) {
            printSubHeader("GRAPH MODULE DEMONSTRATION");
            System.out.println("  1. Build & Visualize Recruitment Relationship Graph");
            System.out.println("  2. Run standard Graph algorithms (BFS, DFS, Prim's MST)");
            System.out.println("  3. Back to Main Menu");
            System.out.println("--------------------------------------------------");
            System.out.print("Select an option (1-3): ");

            int choice = readIntInput();
            switch (choice) {
                case 1:
                    visualizeRelationalGraph();
                    break;
                case 2:
                    System.out.println("\nExecuting standard Graph test runner...");
                    Graph.main(null);
                    pressEnterToContinue();
                    break;
                case 3:
                    back = true;
                    break;
                default:
                    System.out.println("[ERROR] Invalid choice. Select 1-3.");
                    pressEnterToContinue();
            }
        }
    }

    private static void visualizeRelationalGraph() {
        System.out.println("\n--- Relational Graph (Candidates -> Skills -> Jobs) ---");
        CustomLinkedList<Candidate> candidates = candidateRegistry.getAllCandidates();
        CustomLinkedList<Job> jobs = jobRegistry.getAllJobs();

        if (candidates.isEmpty() || jobs.isEmpty()) {
            System.out.println("Candidates and Jobs must both be registered to build graph.");
            pressEnterToContinue();
            return;
        }

        Graph recruitmentGraph = new Graph();

        // Map vertices
        for (Candidate c : candidates) {
            Graph.Vertex vCand = new Graph.Vertex("C" + c.getId(), c.getName(), Graph.VertexType.CANDIDATE, c);
            recruitmentGraph.addVertex(vCand);
            for (Skill skill : c.getSkills()) {
                Graph.Vertex vSkill = new Graph.Vertex("S" + skill.getId(), skill.getName(), Graph.VertexType.SKILL, skill);
                recruitmentGraph.addEdge(vCand, vSkill, c.getExperience()); // weight represents candidate exp
            }
        }

        for (Job j : jobs) {
            Graph.Vertex vJob = new Graph.Vertex("J" + j.getId(), j.getTitle(), Graph.VertexType.JOB, j);
            recruitmentGraph.addVertex(vJob);
            for (Skill skill : j.getRequiredSkills()) {
                Graph.Vertex vSkill = new Graph.Vertex("S" + skill.getId(), skill.getName(), Graph.VertexType.SKILL, skill);
                recruitmentGraph.addEdge(vSkill, vJob, j.getExperience()); // weight represents minimum experience required
            }
        }

        recruitmentGraph.visualize();
        pressEnterToContinue();
    }

    // ==========================================
    // MODULE 5: SORTING DEMONSTRATION
    // ==========================================
    private static void handleSortingMenu() {
        boolean back = false;
        while (!back) {
            printSubHeader("SORTING MODULE DEMONSTRATION");
            System.out.println("  1. Run Merge Sort Demonstration");
            System.out.println("  2. Run Quick Sort Demonstration");
            System.out.println("  3. Run Heap Sort Demonstration");
            System.out.println("  4. Run Radix Sort Demonstration");
            System.out.println("  5. Back to Main Menu");
            System.out.println("--------------------------------------------------");
            System.out.print("Select an option (1-5): ");

            int choice = readIntInput();
            switch (choice) {
                case 1:
                    MergeSort.main(null);
                    pressEnterToContinue();
                    break;
                case 2:
                    QuickSort.main(null);
                    pressEnterToContinue();
                    break;
                case 3:
                    HeapSort.main(null);
                    pressEnterToContinue();
                    break;
                case 4:
                    RadixSort.main(null);
                    pressEnterToContinue();
                    break;
                case 5:
                    back = true;
                    break;
                default:
                    System.out.println("[ERROR] Invalid choice. Select 1-5.");
                    pressEnterToContinue();
            }
        }
    }

    // ==========================================
    // MODULE 6: OPTIMIZATION DEMONSTRATION
    // ==========================================
    private static void handleOptimizationMenu() {
        boolean back = false;
        while (!back) {
            printSubHeader("OPTIMIZATION MODULE DEMONSTRATION");
            System.out.println("  1. Interview Scheduling Optimizer (Activity Selection)");
            System.out.println("  2. Skill Acquisition Optimizer (Fractional Knapsack)");
            System.out.println("  3. Candidate Hiring Selection Optimizer (0/1 Knapsack)");
            System.out.println("  4. Career Growth Progression Optimizer (LIS)");
            System.out.println("  5. Back to Main Menu");
            System.out.println("--------------------------------------------------");
            System.out.print("Select an option (1-5): ");

            int choice = readIntInput();
            switch (choice) {
                case 1:
                    ActivitySelection.main(null);
                    pressEnterToContinue();
                    break;
                case 2:
                    FractionalKnapsack.main(null);
                    pressEnterToContinue();
                    break;
                case 3:
                    ZeroOneKnapsack.main(null);
                    pressEnterToContinue();
                    break;
                case 4:
                    LIS.main(null);
                    pressEnterToContinue();
                    break;
                case 5:
                    back = true;
                    break;
                default:
                    System.out.println("[ERROR] Invalid choice. Select 1-5.");
                    pressEnterToContinue();
            }
        }
    }

    // ==========================================
    // MODULE 7: REPORTS & MATCHING
    // ==========================================
    private static void handleReportsMenu() {
        boolean back = false;
        while (!back) {
            printSubHeader("SYSTEM REPORTS & TALENT MATCHING");
            System.out.println("  1. Generate Complete System Summary Report");
            System.out.println("  2. Run Matching Engine for a Candidate");
            System.out.println("  3. Print Custom Match Report between Candidate & Job");
            System.out.println("  4. Back to Main Menu");
            System.out.println("--------------------------------------------------");
            System.out.print("Select an option (1-4): ");

            int choice = readIntInput();
            switch (choice) {
                case 1:
                    reportService.generateSystemSummary(candidateRegistry, jobRegistry);
                    pressEnterToContinue();
                    break;
                case 2:
                    runMatchingEngine();
                    break;
                case 3:
                    printMatchReport();
                    break;
                case 4:
                    back = true;
                    break;
                default:
                    System.out.println("[ERROR] Invalid choice. Select 1-4.");
                    pressEnterToContinue();
            }
        }
    }

    private static void runMatchingEngine() {
        System.out.println("\n--- Run Talent Matching Engine ---");
        CustomLinkedList<Candidate> candidates = candidateRegistry.getAllCandidates();
        if (candidates.isEmpty()) {
            System.out.println("No candidates registered. Please add a candidate first.");
            pressEnterToContinue();
            return;
        }

        System.out.println("Available Candidates:");
        for (Candidate c : candidates) {
            System.out.printf("  [%d] %s\n", c.getId(), c.getName());
        }

        System.out.print("Select Candidate ID: ");
        int candId = readIntInput();
        Candidate target = candidateRegistry.findCandidateById(candId);
        if (target == null) {
            System.out.println("[ERROR] Candidate ID not found.");
            pressEnterToContinue();
            return;
        }

        System.out.println("\nSearching matches for candidate: " + target.getName());
        CustomLinkedList<MatchRecord> matches = matchEngine.findMatchesForCandidate(target, jobRegistry);
        if (matches.isEmpty()) {
            System.out.println("No job postings available for matching.");
        } else {
            System.out.println("Calculated Matches (Sorted by Match Score Descending):");
            for (MatchRecord record : matches) {
                System.out.printf("  Job: %-30s | Score: %.2f%%\n", record.getJob().getTitle(), record.getMatchScore());
            }
        }
        pressEnterToContinue();
    }

    private static void printMatchReport() {
        System.out.println("\n--- Custom Match Report Creator ---");
        CustomLinkedList<Candidate> candidates = candidateRegistry.getAllCandidates();
        CustomLinkedList<Job> jobs = jobRegistry.getAllJobs();

        if (candidates.isEmpty() || jobs.isEmpty()) {
            System.out.println("Both candidates and jobs must be registered.");
            pressEnterToContinue();
            return;
        }

        System.out.println("Available Candidates:");
        for (Candidate c : candidates) {
            System.out.printf("  [%d] %s\n", c.getId(), c.getName());
        }
        System.out.print("Select Candidate ID: ");
        int candId = readIntInput();
        Candidate targetCand = candidateRegistry.findCandidateById(candId);

        System.out.println("\nAvailable Jobs:");
        for (Job j : jobs) {
            System.out.printf("  [%d] %s\n", j.getId(), j.getTitle());
        }
        System.out.print("Select Job ID: ");
        int jobId = readIntInput();
        Job targetJob = jobRegistry.findJobById(jobId);

        if (targetCand == null || targetJob == null) {
            System.out.println("[ERROR] Candidate or Job ID invalid.");
            pressEnterToContinue();
            return;
        }

        MatchRecord record = matchEngine.calculateMatch(targetCand, targetJob);
        reportService.generateMatchReport(record);
        pressEnterToContinue();
    }

    // ==========================================
    // UTILITY METHODS
    // ==========================================
    private static void printBanner() {
        System.out.println("\n==================================================");
        System.out.println("      JOBMATCH PRO X: MAIN INTEGRATION PORTAL      ");
        System.out.println("==================================================");
    }

    private static void printSubHeader(String header) {
        System.out.println("\n==================================================");
        System.out.println("  " + header);
        System.out.println("==================================================");
    }

    private static void pressEnterToContinue() {
        System.out.print("\nPress Enter to return...");
        scanner.nextLine();
    }

    private static int readIntInput() {
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("[WARNING] Non-numeric input detected. Please enter a valid number: ");
            }
        }
    }
}
