package com.jobmatchprox.dsa.optimization;

import com.jobmatchprox.dsa.list.CustomLinkedList;


public class ZeroOneKnapsack {

    
    public static class CandidateHiringItem {
        private final String name;
        private final int salary; 
        private final int rating;

        public CandidateHiringItem(String name, int salary, int rating) {
            if (salary <= 0) {
                throw new IllegalArgumentException("Salary must be positive.");
            }
            if (rating < 0) {
                throw new IllegalArgumentException("Rating cannot be negative.");
            }
            this.name = name;
            this.salary = salary;
            this.rating = rating;
        }

        public String getName() {
            return name;
        }

        public int getSalary() {
            return salary;
        }

        public int getRating() {
            return rating;
        }

        @Override
        public String toString() {
            return String.format("Candidate: %-12s | Cost (Salary): $%5d | Rating (Value): %3d", 
                name, salary, rating);
        }
    }

   
    public static CustomLinkedList<CandidateHiringItem> selectOptimalCandidates(
            CustomLinkedList<CandidateHiringItem> candidates, int budget) {
        
        CustomLinkedList<CandidateHiringItem> selected = new CustomLinkedList<>();
        if (candidates == null || candidates.isEmpty() || budget <= 0) {
            return selected;
        }

        int n = candidates.size();
        CandidateHiringItem[] arr = new CandidateHiringItem[n];
        int idx = 0;
        for (CandidateHiringItem item : candidates) {
            arr[idx++] = item;
        }

       
        int[][] dp = new int[n + 1][budget + 1];

       
        for (int i = 1; i <= n; i++) {
            CandidateHiringItem current = arr[i - 1];
            for (int w = 0; w <= budget; w++) {
                if (current.getSalary() <= w) {
                   
                    dp[i][w] = Math.max(
                        current.getRating() + dp[i - 1][w - current.getSalary()], 
                        dp[i - 1][w]
                    );
                } else {
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        
        int w = budget;
        for (int i = n; i > 0; i--) {
            if (dp[i][w] != dp[i - 1][w]) {
                CandidateHiringItem chosen = arr[i - 1];
                selected.add(chosen);
                w -= chosen.getSalary();
            }
        }

        return selected;
    }

    
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("      0/1 KNAPSACK: CANDIDATE SELECTOR OPTIMIZER   ");
        System.out.println("==================================================");
        System.out.println("Time Complexity: O(N * Budget) - Dynamic Programming");
        System.out.println("Space Complexity: O(N * Budget) matrix");
        System.out.println("==================================================");

        CustomLinkedList<CandidateHiringItem> candidates = new CustomLinkedList<>();
        candidates.add(new CandidateHiringItem("Edward", 12000, 85));
        candidates.add(new HiringManagerCandidate("Arya", 8000, 75)); 
        candidates.add(new CandidateHiringItem("Jon", 15000, 90));
        candidates.add(new CandidateHiringItem("Sansa", 10000, 78));
        candidates.add(new CandidateHiringItem("Bran", 6000, 60));

        System.out.println("Candidate Registry Pool:");
        for (CandidateHiringItem c : candidates) {
            System.out.println("  " + c);
        }

        int recruitmentBudget = 25000; 
        System.out.println("\nRecruitment Budget Available: $" + recruitmentBudget);
        System.out.println("Running 0/1 Knapsack Optimization...");

        CustomLinkedList<CandidateHiringItem> hireList = selectOptimalCandidates(candidates, recruitmentBudget);

        System.out.println("\nOptimal Candidate Selection Team to Hire:");
        int totalSalaryCost = 0;
        int totalCompetencyScore = 0;
        for (CandidateHiringItem c : hireList) {
            System.out.println("  Hired: " + c.getName() + " (Cost: $" + c.getSalary() + ", Rating: " + c.getRating() + ")");
            totalSalaryCost += c.getSalary();
            totalCompetencyScore += c.getRating();
        }

        System.out.println("--------------------------------------------------");
        System.out.printf("Total Budget Spent: $%d / $%d\n", totalSalaryCost, recruitmentBudget);
        System.out.printf("Total Team Competency rating: %d points\n", totalCompetencyScore);
        System.out.println("==================================================");
    }

    private static class HiringManagerCandidate extends CandidateHiringItem {
        public HiringManagerCandidate(String name, int salary, int rating) {
            super(name, salary, rating);
        }
    }
}
