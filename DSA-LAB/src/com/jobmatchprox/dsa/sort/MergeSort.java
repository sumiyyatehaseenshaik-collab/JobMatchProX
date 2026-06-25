package com.jobmatchprox.dsa.sort;

import com.jobmatchprox.dsa.list.CustomLinkedList;
import com.jobmatchprox.model.Candidate;
import com.jobmatchprox.model.Job;
import com.jobmatchprox.matching.MatchRecord;
import java.util.Comparator;

/**
 * Merge Sort implementation for JobMatch Pro X.
 * 
 * --- Time & Space Complexity Analysis ---
 * - Best-Case Time Complexity: O(N log N)
 * - Average-Case Time Complexity: O(N log N)
 * - Worst-Case Time Complexity: O(N log N)
 * - Auxiliary Space Complexity: O(N) (stable, requires extra memory to merge sub-arrays)
 * 
 * Rationale: Merge Sort is a divide-and-conquer algorithm. It is stable, meaning that
 * equal elements retain their relative order. This is highly useful in job matching when
 * sorting candidates or jobs with identical qualifications or match scores.
 */
public class MergeSort {

    /**
     * Sorts the CustomLinkedList using the Merge Sort algorithm.
     *
     * @param <T>        the type of elements in the list
     * @param list       the list of elements to be sorted
     * @param comparator the comparator determining the sort order
     */
    @SuppressWarnings("unchecked")
    public static <T> void sort(CustomLinkedList<T> list, Comparator<T> comparator) {
        if (list == null || list.size() <= 1) {
            return;
        }

        // Copy elements to array for fast indexed access
        T[] array = (T[]) new Object[list.size()];
        int idx = 0;
        for (T item : list) {
            array[idx++] = item;
        }

        mergeSortRecursive(array, 0, array.length - 1, comparator);

        // Re-populate the custom list with the sorted elements
        list.clear();
        for (T item : array) {
            list.add(item);
        }
    }

    private static <T> void mergeSortRecursive(T[] array, int left, int right, Comparator<T> comparator) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSortRecursive(array, left, mid, comparator);
            mergeSortRecursive(array, mid + 1, right, comparator);
            merge(array, left, mid, right, comparator);
        }
    }

    @SuppressWarnings("unchecked")
    private static <T> void merge(T[] array, int left, int mid, int right, Comparator<T> comparator) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        T[] L = (T[]) new Object[n1];
        T[] R = (T[]) new Object[n2];

        System.arraycopy(array, left, L, 0, n1);
        System.arraycopy(array, mid + 1, R, 0, n2);

        int i = 0, j = 0;
        int k = left;

        while (i < n1 && j < n2) {
            if (comparator.compare(L[i], R[j]) <= 0) {
                array[k] = L[i];
                i++;
            } else {
                array[k] = R[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            array[k] = L[i];
            i++;
            k++;
        }

        while (j < n2) {
            array[k] = R[j];
            j++;
            k++;
        }
    }

    /**
     * Main method running a demonstration of Merge Sort with sample data.
     */
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("            MERGE SORT DEMONSTRATION             ");
        System.out.println("==================================================");
        System.out.println("Time Complexity: O(N log N) - Best, Avg, Worst");
        System.out.println("Space Complexity: O(N) Auxiliary");
        System.out.println("Stability: Stable (Preserves relative order of duplicate elements)");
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
        matchRecords.add(new MatchRecord(candidates.get(0), targetJob, 85.5));
        matchRecords.add(new MatchRecord(candidates.get(1), targetJob, 92.0));
        matchRecords.add(new MatchRecord(candidates.get(2), targetJob, 64.3));
        matchRecords.add(new MatchRecord(candidates.get(3), targetJob, 98.7));
        matchRecords.add(new MatchRecord(candidates.get(4), targetJob, 77.2));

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
