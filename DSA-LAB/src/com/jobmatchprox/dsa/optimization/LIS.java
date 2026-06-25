package com.jobmatchprox.dsa.optimization;

import com.jobmatchprox.dsa.list.CustomLinkedList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;


public class LIS {

    public static class CareerRole {
        private final String title;
        private final int year;
        private final int tierLevel;

        public CareerRole(String title, int year, int tierLevel) {
            if (tierLevel < 0) {
                throw new IllegalArgumentException("Tier level cannot be negative.");
            }
            this.title = title;
            this.year = year;
            this.tierLevel = tierLevel;
        }

        public String getTitle() {
            return title;
        }

        public int getYear() {
            return year;
        }

        public int getTierLevel() {
            return tierLevel;
        }

        @Override
        public String toString() {
            return String.format("%d: %-25s (Tier Level: %d)", year, title, tierLevel);
        }
    }

   
    public static CustomLinkedList<CareerRole> findCareerProgression(CustomLinkedList<CareerRole> history) {
        CustomLinkedList<CareerRole> progression = new CustomLinkedList<>();
        if (history == null || history.isEmpty()) {
            return progression;
        }

        int n = history.size();
        CareerRole[] arr = new CareerRole[n];
        int idx = 0;
        for (CareerRole r : history) {
            arr[idx++] = r;
        }

        
        int[] dp = new int[n];
       
        int[] parent = new int[n];
        
        Arrays.fill(dp, 1);
        Arrays.fill(parent, -1);

        int maxLength = 1;
        int maxIndex = 0;

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (arr[j].getTierLevel() < arr[i].getTierLevel() && dp[j] + 1 > dp[i]) {
                    dp[i] = dp[j] + 1;
                    parent[i] = j;
                }
            }
            if (dp[i] > maxLength) {
                maxLength = dp[i];
                maxIndex = i;
            }
        }

        List<CareerRole> temp = new ArrayList<>();
        int curr = maxIndex;
        while (curr != -1) {
            temp.add(arr[curr]);
            curr = parent[curr];
        }

        Collections.reverse(temp);

        for (CareerRole r : temp) {
            progression.add(r);
        }

        return progression;
    }

    
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("          LONGEST INCREASING SUBSEQUENCE (LIS)    ");
        System.out.println("==================================================");
        System.out.println("Time Complexity: O(N^2) - Dynamic Programming");
        System.out.println("Space Complexity: O(N) auxiliary arrays");
        System.out.println("==================================================");

        CustomLinkedList<CareerRole> history = new CustomLinkedList<>();
        history.add(new CareerRole("Junior Developer", 2016, 1));
        history.add(new CareerRole("System Analyst", 2018, 2));
        history.add(new CareerRole("QA Engineer", 2019, 1));
        history.add(new CareerRole("Mid Software Engineer", 2020, 3));
        history.add(new CareerRole("Support Lead", 2021, 2)); 
        history.add(new CareerRole("Senior Developer", 2022, 4));
        history.add(new CareerRole("Technical Manager", 2024, 4)); 
        history.add(new CareerRole("Principal Architect", 2025, 5));

        System.out.println("Candidate Career Timeline History:");
        for (CareerRole role : history) {
            System.out.println("  " + role);
        }

        System.out.println("\nRunning LIS Career Progression Analysis...");
        CustomLinkedList<CareerRole> path = findCareerProgression(history);

        System.out.println("\nLongest Positive Career Growth Path Identified:");
        int steps = 1;
        for (CareerRole role : path) {
            System.out.printf("  Step #%d: %s\n", steps++, role);
        }
        System.out.println("--------------------------------------------------");
        System.out.println("Progression Length: " + path.size() + " positive steps out of " + history.size() + " total changes");
        System.out.println("==================================================");
    }
}
