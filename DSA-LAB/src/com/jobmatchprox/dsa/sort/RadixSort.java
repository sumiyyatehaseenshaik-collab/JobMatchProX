package com.jobmatchprox.dsa.sort;

import com.jobmatchprox.dsa.list.CustomLinkedList;
import com.jobmatchprox.model.Candidate;
import com.jobmatchprox.model.Job;
import com.jobmatchprox.matching.MatchRecord;
import java.util.Arrays;

/**
 * Radix Sort implementation for JobMatch Pro X.
 * 
 * --- Time & Space Complexity Analysis ---
 * - Time Complexity: O(d * (N + k))
 *   where d is the number of digits/passes, N is the number of elements,
 *   and k is the radix base (base 10).
 * - Auxiliary Space Complexity: O(N + k)
 * 
 * Rationale: Radix Sort is a non-comparative integer sorting algorithm. By scaling scores or utilizing
 * naturally occurring integer properties (such as candidate and job IDs, or experience levels), it is
 * possible to sort values in linear time O(N), bypassing the O(N log N) limit of comparison-based sorting.
 */
public class RadixSort {

    /**
     * Sorts Candidates by ID in ascending order using Radix Sort.
     */
    public static void sortCandidatesById(CustomLinkedList<Candidate> list) {
        if (list == null || list.size() <= 1) {
            return;
        }

        Candidate[] array = new Candidate[list.size()];
        int idx = 0;
        for (Candidate c : list) {
            array[idx++] = c;
        }

        // Find max ID to determine number of digits
        int maxId = array[0].getId();
        for (Candidate c : array) {
            if (c.getId() > maxId) {
                maxId = c.getId();
            }
        }

        // Do counting sort for every digit. exp is 10^i where i is current digit number
        for (int exp = 1; maxId / exp > 0; exp *= 10) {
            countingSortCandidates(array, exp);
        }

        list.clear();
        for (Candidate c : array) {
            list.add(c);
        }
    }

    private static void countingSortCandidates(Candidate[] array, int exp) {
        int n = array.length;
        Candidate[] output = new Candidate[n];
        int[] count = new int[10];
        Arrays.fill(count, 0);

        for (Candidate candidate : array) {
            int digit = (candidate.getId() / exp) % 10;
            count[digit]++;
        }

        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        for (int i = n - 1; i >= 0; i--) {
            int digit = (array[i].getId() / exp) % 10;
            output[count[digit] - 1] = array[i];
            count[digit]--;
        }

        System.arraycopy(output, 0, array, 0, n);
    }

    /**
     * Sorts Jobs by required experience in ascending order using Radix Sort.
     */
    public static void sortJobsByExperience(CustomLinkedList<Job> list) {
        if (list == null || list.size() <= 1) {
            return;
        }

        Job[] array = new Job[list.size()];
        int idx = 0;
        for (Job j : list) {
            array[idx++] = j;
        }

        int maxExp = array[0].getExperience();
        for (Job j : array) {
            if (j.getExperience() > maxExp) {
                maxExp = j.getExperience();
            }
        }

        // Handle the case where maxExp is 0
        if (maxExp == 0) {
            return;
        }

        for (int exp = 1; maxExp / exp > 0; exp *= 10) {
            countingSortJobs(array, exp);
        }

        list.clear();
        for (Job j : array) {
            list.add(j);
        }
    }

    private static void countingSortJobs(Job[] array, int exp) {
        int n = array.length;
        Job[] output = new Job[n];
        int[] count = new int[10];
        Arrays.fill(count, 0);

        for (Job job : array) {
            int digit = (job.getExperience() / exp) % 10;
            count[digit]++;
        }

        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        for (int i = n - 1; i >= 0; i--) {
            int digit = (array[i].getExperience() / exp) % 10;
            output[count[digit] - 1] = array[i];
            count[digit]--;
        }

        System.arraycopy(output, 0, array, 0, n);
    }

    /**
     * Sorts MatchRecords by score in descending order using Radix Sort.
     * Scale factor of 100 is applied to retain decimal digits.
     */
    public static void sortMatchRecordsByScoreDesc(CustomLinkedList<MatchRecord> list) {
        if (list == null || list.size() <= 1) {
            return;
        }

        MatchRecord[] array = new MatchRecord[list.size()];
        int idx = 0;
        for (MatchRecord r : list) {
            array[idx++] = r;
        }

        // Calculate scaled scores: score * 100 (assuming scores are between 0 and 100)
        int[] scaledScores = new int[array.length];
        int maxScaled = 0;
        for (int i = 0; i < array.length; i++) {
            scaledScores[i] = (int) Math.round(array[i].getMatchScore() * 100);
            if (scaledScores[i] > maxScaled) {
                maxScaled = scaledScores[i];
            }
        }

        // Do radix sort (ascending first)
        if (maxScaled > 0) {
            for (int exp = 1; maxScaled / exp > 0; exp *= 10) {
                countingSortMatchRecords(array, scaledScores, exp);
            }
        }

        // Reconstruct back in descending order to list
        list.clear();
        for (int i = array.length - 1; i >= 0; i--) {
            list.add(array[i]);
        }
    }

    private static void countingSortMatchRecords(MatchRecord[] array, int[] scaledScores, int exp) {
        int n = array.length;
        MatchRecord[] output = new MatchRecord[n];
        int[] outputScores = new int[n];
        int[] count = new int[10];
        Arrays.fill(count, 0);

        for (int score : scaledScores) {
            int digit = (score / exp) % 10;
            count[digit]++;
        }

        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        for (int i = n - 1; i >= 0; i--) {
            int digit = (scaledScores[i] / exp) % 10;
            output[count[digit] - 1] = array[i];
            outputScores[count[digit] - 1] = scaledScores[i];
            count[digit]--;
        }

        System.arraycopy(output, 0, array, 0, n);
        System.arraycopy(outputScores, 0, scaledScores, 0, n);
    }

    /**
     * Main method running a demonstration of Radix Sort with sample data.
     */
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("            RADIX SORT DEMONSTRATION             ");
        System.out.println("==================================================");
        System.out.println("Time Complexity: O(d * (N + k)) - Best, Avg, Worst");
        System.out.println("Space Complexity: O(N + k) Auxiliary");
        System.out.println("Stability: Stable");
        System.out.println("==================================================");

        // 1. CANDIDATE SORTING BY ID: Sort candidates by ID ascending
        System.out.println("\n--- 1. Candidate ID Sorting (Ascending) ---");
        CustomLinkedList<Candidate> candidates = new CustomLinkedList<>();
        candidates.add(new Candidate(109, "Edward Stark", 5, "Immediate"));
        candidates.add(new Candidate(102, "Arya Stark", 2, "Immediate"));
        candidates.add(new Candidate(108, "Jon Snow", 7, "Immediate"));
        candidates.add(new Candidate(101, "Sansa Stark", 3, "2 Weeks Notice"));
        candidates.add(new Candidate(103, "Bran Stark", 1, "Immediate"));

        System.out.println("Before Sorting:");
        for (Candidate c : candidates) {
            System.out.printf("  [ID: %d] Name: %s\n", c.getId(), c.getName());
        }

        sortCandidatesById(candidates);

        System.out.println("\nAfter Sorting (Candidate ID Ascending):");
        for (Candidate c : candidates) {
            System.out.printf("  [ID: %d] Name: %s\n", c.getId(), c.getName());
        }

        // 2. JOB EXPERIENCE SORTING: Sort jobs by required experience ascending
        System.out.println("\n--- 2. Job Experience Sorting (Ascending) ---");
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

        sortJobsByExperience(jobs);

        System.out.println("\nAfter Sorting (Job Required Experience Ascending):");
        for (Job j : jobs) {
            System.out.printf("  [ID: %d] Title: %-30s | Req Exp: %d yrs\n", j.getId(), j.getTitle(), j.getExperience());
        }

        // 3. TOP APPLICANTS: Sort MatchRecords by score descending (using scaled scores)
        System.out.println("\n--- 3. Top Applicants (By Match Score Descending via Radix Sort) ---");
        CustomLinkedList<MatchRecord> matchRecords = new CustomLinkedList<>();
        Job targetJob = new Job(999, "Full Stack Engineer", "High", 3);
        matchRecords.add(new MatchRecord(candidates.get(0), targetJob, 85.54));
        matchRecords.add(new MatchRecord(candidates.get(1), targetJob, 92.11));
        matchRecords.add(new MatchRecord(candidates.get(2), targetJob, 60.00));
        matchRecords.add(new MatchRecord(candidates.get(3), targetJob, 78.35));
        matchRecords.add(new MatchRecord(candidates.get(4), targetJob, 95.89));

        System.out.println("Before Sorting:");
        for (MatchRecord r : matchRecords) {
            System.out.printf("  Candidate: %-15s | Score: %.2f%%\n", r.getCandidate().getName(), r.getMatchScore());
        }

        sortMatchRecordsByScoreDesc(matchRecords);

        System.out.println("\nAfter Sorting (Top Applicants first):");
        for (MatchRecord r : matchRecords) {
            System.out.printf("  Candidate: %-15s | Score: %.2f%%\n", r.getCandidate().getName(), r.getMatchScore());
        }

        System.out.println("==================================================");
    }
}
