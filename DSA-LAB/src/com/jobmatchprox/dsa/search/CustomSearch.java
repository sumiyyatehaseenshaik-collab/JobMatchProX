package com.jobmatchprox.dsa.search;

import com.jobmatchprox.dsa.list.CustomLinkedList;
import java.util.Comparator;


public class CustomSearch {

    
    public static <T> int linearSearch(CustomLinkedList<T> list, T target) {
        int index = 0;
        for (T item : list) {
            if (item != null && item.equals(target)) {
                return index;
            }
            index++;
        }
        return -1;
    }

    
    public static <T> int binarySearch(CustomLinkedList<T> list, T target, Comparator<T> comparator) {
        // Simple search stub
        int low = 0;
        int high = list.size() - 1;

        while (low <= high) {
            int mid = (low + high) >>> 1;
            T midVal = list.get(mid);
            int cmp = comparator.compare(midVal, target);

            if (cmp < 0) {
                low = mid + 1;
            } else if (cmp > 0) {
                high = mid - 1;
            } else {
                return mid; 
            }
        }
        return -(low + 1); 
        }
}
