package com.jobmatchprox.dsa.optimization;

import com.jobmatchprox.dsa.list.CustomLinkedList;
import java.util.ArrayList;
import java.util.List;


public class FractionalKnapsack {

   
    public static class SkillItem {
        private final String name;
        private final double weight; 
        private final double value;  

        public SkillItem(String name, double weight, double value) {
            if (weight <= 0) {
                throw new IllegalArgumentException("Weight must be greater than zero.");
            }
            if (value < 0) {
                throw new IllegalArgumentException("Value cannot be negative.");
            }
            this.name = name;
            this.weight = weight;
            this.value = value;
        }

        public String getName() {
            return name;
        }

        public double getWeight() {
            return weight;
        }

        public double getValue() {
            return value;
        }

        public double getRatio() {
            return value / weight;
        }

        @Override
        public String toString() {
            return String.format("%-15s | Weight (Hours): %5.1f | Value (Points): %5.1f | Ratio: %5.2f", 
                name, weight, value, getRatio());
        }
    }

   
    public static class Allocation {
        private final SkillItem item;
        private final double fraction; 
        public Allocation(SkillItem item, double fraction) {
            this.item = item;
            this.fraction = fraction;
        }

        public SkillItem getItem() {
            return item;
        }

        public double getFraction() {
            return fraction;
        }

        public double getUsedWeight() {
            return item.getWeight() * fraction;
        }

        public double getGainedValue() {
            return item.getValue() * fraction;
        }

        @Override
        public String toString() {
            return String.format("  %-15s : Allocated %5.1f%% (Uses %5.1f / %5.1f hours, Grains %5.1f / %5.1f value points)", 
                item.getName(), fraction * 100, getUsedWeight(), item.getWeight(), getGainedValue(), item.getValue());
        }
    }

   
    public static CustomLinkedList<Allocation> optimizeSkills(CustomLinkedList<SkillItem> items, double capacity) {
        CustomLinkedList<Allocation> allocations = new CustomLinkedList<>();
        if (items == null || items.isEmpty() || capacity <= 0) {
            return allocations;
        }

        List<SkillItem> list = new ArrayList<>();
        for (SkillItem item : items) {
            list.add(item);
        }

        
        list.sort((a, b) -> Double.compare(b.getRatio(), a.getRatio()));

        double remainingCapacity = capacity;

        for (SkillItem item : list) {
            if (remainingCapacity <= 0) {
                break;
            }

            if (item.getWeight() <= remainingCapacity) {
                
                allocations.add(new Allocation(item, 1.0));
                remainingCapacity -= item.getWeight();
            } else {
                
                double fraction = remainingCapacity / item.getWeight();
                allocations.add(new Allocation(item, fraction));
                remainingCapacity = 0; 
            }
        }

        return allocations;
    }


   
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("     FRACTIONAL KNAPSACK: SKILL OPTIMIZER         ");
        System.out.println("==================================================");
        System.out.println("Time Complexity: O(N log N) - Ratio sort based");
        System.out.println("Space Complexity: O(N) auxiliary");
        System.out.println("==================================================");

        // Candidate skills list:
        CustomLinkedList<SkillItem> skills = new CustomLinkedList<>();
        skills.add(new SkillItem("Java Mastery", 40.0, 80.0));     
        skills.add(new SkillItem("Docker Basics", 10.0, 30.0));    
        skills.add(new SkillItem("AWS Certified", 30.0, 75.0));    
        skills.add(new SkillItem("React Intro", 20.0, 35.0));     
        skills.add(new SkillItem("SQL Queries", 15.0, 45.0));     

        System.out.println("Available Skills to Learn:");
        for (SkillItem item : skills) {
            System.out.println("  " + item);
        }

        double timeBudget = 60.0; 
        System.out.println("\nTime Budget Available: " + timeBudget + " hours");
        System.out.println("Running Fractional Knapsack Optimization...");

        CustomLinkedList<Allocation> plan = optimizeSkills(skills, timeBudget);

        System.out.println("\nOptimal Skill Learning Allocation Plan:");
        double totalHoursUsed = 0;
        double totalValueGained = 0;
        for (Allocation alloc : plan) {
            System.out.println(alloc);
            totalHoursUsed += alloc.getUsedWeight();
            totalValueGained += alloc.getGainedValue();
        }

        System.out.println("--------------------------------------------------");
        System.out.printf("Total Time Invested: %.1f / %.1f hours\n", totalHoursUsed, timeBudget);
        System.out.printf("Total Skill Value Gained: %.2f points\n", totalValueGained);
        System.out.println("==================================================");
    }
}
