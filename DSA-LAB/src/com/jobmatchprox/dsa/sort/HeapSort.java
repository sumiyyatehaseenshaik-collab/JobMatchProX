package com.jobmatchprox.dsa.sort;

import com.jobmatchprox.dsa.list.CustomLinkedList;
import com.jobmatchprox.model.Candidate;
import com.jobmatchprox.model.Job;
import com.jobmatchprox.matching.MatchRecord;
import java.util.Comparator;


public class HeapSort {

    
    @SuppressWarnings("unchecked")
    public static <T> void sort(CustomLinkedList<T> list, Comparator<T> comparator) {
        if (list == null || list.size() <= 1) {
            return;
        }

        
        T[] array = (T[]) new Object[list.size()];
        int idx = 0;
        for (T item : list) {
            array[idx++] = item;
        }

        int n = array.length;

        
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(array, n, i, comparator);
        }

        
        for (int i = n - 1; i > 0; i--) {
           
            T temp = array[0];
            array[0] = array[i];
            array[i] = temp;

           
            heapify(array, i, 0, comparator);
        }

        
        list.clear();
        for (T item : array) {
            list.add(item);
        }
    }

    private static <T> void heapify(T[] array, int n, int i, Comparator<T> comparator) {
        int largest = i;
        int left = 2 * i + 1; 
        int right = 2 * i + 2; 

     
        if (left < n && comparator.compare(array[left], array[largest]) > 0) {
            largest = left;
        }

        if (right < n && comparator.compare(array[right], array[largest]) > 0) {
            largest = right;
        }

        if (largest != i) {
            T swap = array[i];
            array[i] = array[largest];
            array[largest] = swap;

           
            heapify(array, n, largest, comparator);
        }
    }

   
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("            HEAP SORT DEMONSTRATION             ");
        System.out.println("==================================================");
        System.out.println("Time Complexity: O(N log N) - Best, Avg, Worst");
        System.out.println("Space Complexity: O(1) Auxiliary In-place");
        System.out.println("Stability: Unstable");
        System.out.println("==================================================");

        // 1. CANDIDATE RANKING: Sort candidates by experience descending
        System.out.println("\n--- 1. Candidate Ranking (By Experience Descending) ---");
        CustomLinkedList<Candidate> candidates = new CustomLinkedList<>();
        candidates.add(new Candidate(101, "Alice Smith", 5, "Immediate"));
        candidates.add(new Candidate(102, "Bob Miller", 2, "2 Weeks Notice"));
        candidates.add(new Candidate(103, "Charlie Davis", 8, "Immediate"));
        candidates.add(new Candidate(104, "Diana Prince", 12, "Immediate"));
        candidates.add(new Candidate(105, "Ethan Hunt", 4, "1 Month Notice"));

        System.out.println("Before Sorting:");
        for (Candidate c : candidates) {
            System.out.printf("  [ID: %d] Name: %-15s | Experience: %d yrs\n", c.getId(), c.getName(), c.getExperience());
        }

        // Descending order sort on experience
        sort(candidates, (c1, c2) -> Integer.compare(c2.getExperience(), c1.getExperience()));

        System.out.println("\nAfter Sorting (Top Experienced Candidates first):");
        for (Candidate c : candidates) {
            System.out.printf("  [ID: %d] Name: %-15s | Experience: %d yrs\n", c.getId(), c.getName(), c.getExperience());
        }

        // 2. JOB SORTING: Sort jobs by experience requirements ascending
        System.out.println("\n--- 2. Job Sorting (By Minimum Required Experience Ascending) ---");
        CustomLinkedList<Job> jobs = new CustomLinkedList<>();
        jobs.add(new Job(501, "Senior Java Developer", "High", 4));
        jobs.add(new Job(502, "Junior BI Analyst", "Medium", 1));
        jobs.add(new Job(503, "Cloud Infrastructure Engineer", "High", 6));
        jobs.add(new Job(504, "Lead Solutions Architect", "High", 10));
        jobs.add(new Job(505, "Intern Developer", "Low", 0));

        System.out.println("Before Sorting:");
        for (Job j : jobs) {
            System.out.printf("  [ID: %d] Title: %-30s | Req Exp: %d yrs\n", j.getId(), j.getTitle(), j.getExperience());
        }

        // Ascending order sort on experience requirement
        sort(jobs, (j1, j2) -> Integer.compare(j1.getExperience(), j2.getExperience()));

        System.out.println("\nAfter Sorting (Entry Level to Senior Level):");
        for (Job j : jobs) {
            System.out.printf("  [ID: %d] Title: %-30s | Req Exp: %d yrs\n", j.getId(), j.getTitle(), j.getExperience());
        }

        // 3. TOP APPLICANTS: Sort MatchRecords by score descending
        System.out.println("\n--- 3. Top Applicants (By Match Score Descending) ---");
        CustomLinkedList<MatchRecord> matchRecords = new CustomLinkedList<>();
        Job targetJob = jobs.get(0); // Intern Developer
        matchRecords.add(new MatchRecord(candidates.get(0), targetJob, 89.4));
        matchRecords.add(new MatchRecord(candidates.get(1), targetJob, 91.2));
        matchRecords.add(new MatchRecord(candidates.get(2), targetJob, 68.9));
        matchRecords.add(new MatchRecord(candidates.get(3), targetJob, 97.6));
        matchRecords.add(new MatchRecord(candidates.get(4), targetJob, 75.3));

        System.out.println("Before Sorting:");
        for (MatchRecord record : matchRecords) {
            System.out.printf("  Candidate: %-15s | Match Score: %.1f%%\n", record.getCandidate().getName(), record.getMatchScore());
        }

        // Descending order sort on match score
        sort(matchRecords, (r1, r2) -> Double.compare(r2.getMatchScore(), r1.getMatchScore()));

        System.out.println("\nAfter Sorting (Top Applicants first):");
        for (MatchRecord record : matchRecords) {
            System.out.printf("  Candidate: %-15s | Match Score: %.1f%%\n", record.getCandidate().getName(), record.getMatchScore());
        }

        System.out.println("==================================================");
    }
}
