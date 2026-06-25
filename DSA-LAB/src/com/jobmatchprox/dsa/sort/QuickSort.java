package com.jobmatchprox.dsa.sort;

import com.jobmatchprox.dsa.list.CustomLinkedList;
import com.jobmatchprox.model.Candidate;
import com.jobmatchprox.model.Job;
import com.jobmatchprox.matching.MatchRecord;
import java.util.Comparator;

/**
 * Quick Sort implementation for JobMatch Pro X.
 * 
 * --- Time & Space Complexity Analysis ---
 * - Best-Case Time Complexity: O(N log N)
 * - Average-Case Time Complexity: O(N log N)
 * - Worst-Case Time Complexity: O(N^2) (e.g., when the array is already sorted and pivot selection is poor)
 * - Auxiliary Space Complexity: O(log N) average stack recursion depth.
 * 
 * Rationale: Quick Sort is an highly efficient, in-place sorting algorithm. It is the practical default for
 * generic sorting due to its small constant factors and low overhead, although it is unstable.
 */
public class QuickSort {

    /**
     * Sorts the CustomLinkedList using the Quick Sort algorithm.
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

        quickSortRecursive(array, 0, array.length - 1, comparator);

        // Re-populate the custom list with the sorted elements
        list.clear();
        for (T item : array) {
            list.add(item);
        }
    }

    private static <T> void quickSortRecursive(T[] array, int low, int high, Comparator<T> comparator) {
        if (low < high) {
            int pi = partition(array, low, high, comparator);
            quickSortRecursive(array, low, pi - 1, comparator);
            quickSortRecursive(array, pi + 1, high, comparator);
        }
    }

    private static <T> int partition(T[] array, int low, int high, Comparator<T> comparator) {
        // Median-of-three or mid-element partition strategy to avoid O(N^2) on sorted data.
        // For simplicity of implementation, we pick the middle element as pivot.
        int mid = low + (high - low) / 2;
        T pivot = array[mid];
        
        // Swap pivot with high element to standardise partition
        array[mid] = array[high];
        array[high] = pivot;

        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (comparator.compare(array[j], pivot) <= 0) {
                i++;
                T temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }

        T temp = array[i + 1];
        array[i + 1] = array[high];
        array[high] = temp;

        return i + 1;
    }

    /**
     * Main method running a demonstration of Quick Sort with sample data.
     */
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("            QUICK SORT DEMONSTRATION             ");
        System.out.println("==================================================");
        System.out.println("Time Complexity: O(N log N) Best/Avg, O(N^2) Worst");
        System.out.println("Space Complexity: O(log N) recursion stack");
        System.out.println("Stability: Unstable");
        System.out.println("==================================================");

        // 1. JOB SORTING: Sort jobs by required experience descending
        System.out.println("\n--- 1. Job Sorting (By Experience Descending) ---");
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

        // Descending order sort on experience requirement
        sort(jobs, (j1, j2) -> Integer.compare(j2.getExperience(), j1.getExperience()));

        System.out.println("\nAfter Sorting (Highest experience requirements first):");
        for (Job j : jobs) {
            System.out.printf("  [ID: %d] Title: %-30s | Req Exp: %d yrs\n", j.getId(), j.getTitle(), j.getExperience());
        }

        // 2. CANDIDATE RANKING: Sort candidates by experience ascending
        System.out.println("\n--- 2. Candidate Ranking (By Experience Ascending) ---");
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

        // Ascending order sort on experience
        sort(candidates, (c1, c2) -> Integer.compare(c1.getExperience(), c2.getExperience()));

        System.out.println("\nAfter Sorting (Junior Candidates to Senior Candidates):");
        for (Candidate c : candidates) {
            System.out.printf("  [ID: %d] Name: %-15s | Experience: %d yrs\n", c.getId(), c.getName(), c.getExperience());
        }

        // 3. TOP APPLICANTS: Sort MatchRecords by score descending
        System.out.println("\n--- 3. Top Applicants (By Match Score Descending) ---");
        CustomLinkedList<MatchRecord> matchRecords = new CustomLinkedList<>();
        Job targetJob = jobs.get(0); // Lead Solutions Architect
        matchRecords.add(new MatchRecord(candidates.get(0), targetJob, 76.5));
        matchRecords.add(new MatchRecord(candidates.get(1), targetJob, 52.0));
        matchRecords.add(new MatchRecord(candidates.get(2), targetJob, 88.3));
        matchRecords.add(new MatchRecord(candidates.get(3), targetJob, 95.1));
        matchRecords.add(new MatchRecord(candidates.get(4), targetJob, 69.2));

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
