package com.jobmatchprox.dsa.sort;

import com.jobmatchprox.dsa.list.CustomLinkedList;
import com.jobmatchprox.model.Candidate;
import com.jobmatchprox.model.Job;
import com.jobmatchprox.matching.MatchRecord;

import java.util.Arrays;
import java.util.Comparator;


public class CustomSort {

   
    public static <T> void sort(CustomLinkedList<T> list, Comparator<T> comparator) {
        quickSort(list, comparator);
    }

    

    @SuppressWarnings("unchecked")
    public static <T> void mergeSort(CustomLinkedList<T> list, Comparator<T> comparator) {
        if (list == null || list.size() <= 1) return;

        
        T[] array = (T[]) new Object[list.size()];
        int idx = 0;
        for (T item : list) {
            array[idx++] = item;
        }

        mergeSortRecursive(array, 0, array.length - 1, comparator);

      
        list.clear();
        for (T item : array) {
            list.add(item);
        }
    }

    private static <T> void mergeSortRecursive(T[] array, int left, int right, Comparator<T> comparator) {
        if (left < right) {
            int mid = (left + right) / 2;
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

   

    @SuppressWarnings("unchecked")
    public static <T> void quickSort(CustomLinkedList<T> list, Comparator<T> comparator) {
        if (list == null || list.size() <= 1) return;

        T[] array = (T[]) new Object[list.size()];
        int idx = 0;
        for (T item : list) {
            array[idx++] = item;
        }

        quickSortRecursive(array, 0, array.length - 1, comparator);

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
        T pivot = array[high];
        int i = (low - 1);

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

    

    @SuppressWarnings("unchecked")
    public static <T> void heapSort(CustomLinkedList<T> list, Comparator<T> comparator) {
        if (list == null || list.size() <= 1) return;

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
        int l = 2 * i + 1; 
        int r = 2 * i + 2; 

        if (l < n && comparator.compare(array[l], array[largest]) > 0) {
            largest = l;
        }

        if (r < n && comparator.compare(array[r], array[largest]) > 0) {
            largest = r;
        }

        if (largest != i) {
            T swap = array[i];
            array[i] = array[largest];
            array[largest] = swap;

           
            heapify(array, n, largest, comparator);
        }
    }

    
    public static void radixSortCandidatesById(CustomLinkedList<Candidate> list) {
        if (list == null || list.size() <= 1) return;

        Candidate[] array = new Candidate[list.size()];
        int idx = 0;
        for (Candidate c : list) {
            array[idx++] = c;
        }

       
        int maxId = array[0].getId();
        for (Candidate c : array) {
            if (c.getId() > maxId) {
                maxId = c.getId();
            }
        }

      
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

    
    public static void radixSortJobsByExperience(CustomLinkedList<Job> list) {
        if (list == null || list.size() <= 1) return;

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

    public static void radixSortMatchRecordsByScore(CustomLinkedList<MatchRecord> list) {
        if (list == null || list.size() <= 1) return;

        MatchRecord[] array = new MatchRecord[list.size()];
        int idx = 0;
        for (MatchRecord r : list) {
            array[idx++] = r;
        }

        
        int[] scaledScores = new int[array.length];
        int maxScaled = 0;
        for (int i = 0; i < array.length; i++) {
            scaledScores[i] = (int) (array[i].getMatchScore() * 100);
            if (scaledScores[i] > maxScaled) {
                maxScaled = scaledScores[i];
            }
        }

        for (int exp = 1; maxScaled / exp > 0; exp *= 10) {
            countingSortMatchRecords(array, scaledScores, exp);
        }

        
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

    
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("      SORTING MODULE TEST RUNNER - JOBMATCH        ");
        System.out.println("==================================================");

        // Seeding Test Data
        Candidate c1 = new Candidate(109, "Edward Stark", 5, "Immediate");
        Candidate c2 = new Candidate(102, "Arya Stark", 2, "Immediate");
        Candidate c3 = new Candidate(108, "Jon Snow", 7, "Immediate");
        Candidate c4 = new Candidate(101, "Sansa Stark", 3, "2 Weeks Notice");
        Candidate c5 = new Candidate(103, "Bran Stark", 1, "Immediate");

        Job j1 = new Job(501, "Junior Developer", "High", 1);
        Job j2 = new Job(502, "Mid Developer", "Medium", 3);
        Job j3 = new Job(503, "Senior Architect", "High", 8);
        Job j4 = new Job(504, "DevOps Engineer", "Low", 5);

   
        System.out.println("\n--------------------------------------------------");
        System.out.println(" 1. Merge Sort (Sorting Candidates by Exp Desc)");
        System.out.println("--------------------------------------------------");
        CustomLinkedList<Candidate> mergeList = new CustomLinkedList<>();
        mergeList.add(c1); mergeList.add(c2); mergeList.add(c3); mergeList.add(c4); mergeList.add(c5);

        System.out.println("Before Sort:");
        for (Candidate c : mergeList) System.out.println("  " + c.getName() + " (" + c.getExperience() + " yrs)");

        mergeSort(mergeList, (x, y) -> Integer.compare(y.getExperience(), x.getExperience()));

        System.out.println("\nAfter Merge Sort (Descending):");
        for (Candidate c : mergeList) System.out.println("  " + c.getName() + " (" + c.getExperience() + " yrs)");

        System.out.println("\n--------------------------------------------------");
        System.out.println("  2. Quick Sort (Sorting Jobs by Experience Desc)");
        System.out.println("--------------------------------------------------");
        CustomLinkedList<Job> quickList = new CustomLinkedList<>();
        quickList.add(j1); quickList.add(j2); quickList.add(j3); quickList.add(j4);

        System.out.println("Before Sort:");
        for (Job j : quickList) System.out.println("  " + j.getTitle() + " (" + j.getExperience() + " yrs)");

        quickSort(quickList, (x, y) -> Integer.compare(y.getExperience(), x.getExperience()));

        System.out.println("\nAfter Quick Sort (Descending):");
        for (Job j : quickList) System.out.println("  " + j.getTitle() + " (" + j.getExperience() + " yrs)");

     
        System.out.println("\n--------------------------------------------------");
        System.out.println(" 3. Heap Sort (Sorting Candidates by Exp Ascending)");
        System.out.println("--------------------------------------------------");
        CustomLinkedList<Candidate> heapList = new CustomLinkedList<>();
        heapList.add(c1); heapList.add(c2); heapList.add(c3); heapList.add(c4); heapList.add(c5);

        heapSort(heapList, (x, y) -> Integer.compare(x.getExperience(), y.getExperience()));

        System.out.println("After Heap Sort:");
        for (Candidate c : heapList) System.out.println("  " + c.getName() + " (" + c.getExperience() + " yrs)");

        System.out.println("\n--------------------------------------------------");
        System.out.println("  4. Radix Sort (Sorting Candidates by ID Ascending)");
        System.out.println("--------------------------------------------------");
        CustomLinkedList<Candidate> radixList = new CustomLinkedList<>();
        radixList.add(c1); radixList.add(c2); radixList.add(c3); radixList.add(c4); radixList.add(c5);

        radixSortCandidatesById(radixList);

        System.out.println("After Radix Sort on Candidate IDs:");
        for (Candidate c : radixList) System.out.println("  ID: " + c.getId() + " | " + c.getName());

       
        System.out.println("\n--------------------------------------------------");
        System.out.println(" 5. Radix Sort (Sorting MatchRecords by Score Desc)");
        System.out.println("--------------------------------------------------");
        CustomLinkedList<MatchRecord> matchRecords = new CustomLinkedList<>();
        matchRecords.add(new MatchRecord(c1, j3, 85.54));
        matchRecords.add(new MatchRecord(c2, j1, 92.11));
        matchRecords.add(new MatchRecord(c3, j4, 60.00));
        matchRecords.add(new MatchRecord(c4, j2, 78.35));

        System.out.println("Before Radix Sort:");
        for (MatchRecord r : matchRecords) {
            System.out.printf("  Candidate: %s | Job: %s | Score: %.2f%%\n", 
                r.getCandidate().getName(), r.getJob().getTitle(), r.getMatchScore());
        }

        radixSortMatchRecordsByScore(matchRecords);

        System.out.println("\nAfter Radix Sort (Descending):");
        for (MatchRecord r : matchRecords) {
            System.out.printf("  Candidate: %s | Job: %s | Score: %.2f%%\n", 
                r.getCandidate().getName(), r.getJob().getTitle(), r.getMatchScore());
        }

        System.out.println("\n==================================================");
        System.out.println("             SORT TESTS COMPLETED                 ");
        System.out.println("==================================================");
    }
}
