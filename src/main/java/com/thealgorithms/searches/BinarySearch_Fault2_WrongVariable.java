package com.thealgorithms.searches;

import com.thealgorithms.devutils.searches.SearchAlgorithm;

/**
 * Алдаа 2: Буруу хувьсагч ашигласан хувилбар
 * Энэ код нь median индексээр бус, left индексийн элементтэй харьцуулалт хийдэг.
 * Үүний улмаас хайлтын логик алдагдаж буруу үр дүн гарна.
 */
class BinarySearch_Fault2_WrongVariable implements SearchAlgorithm {

    @Override
    public <T extends Comparable<T>> int find(T[] array, T key) {
        return search(array, key, 0, array.length - 1);
    }

    private <T extends Comparable<T>> int search(T[] array, T key, int left, int right) {
        if (right < left) {
            return -1;
        }

        int median = (left + right) >>> 1;
        // Алдаа: median-ийн оронд left индексийг ашиглаж байна
        int comp = key.compareTo(array[left]);

        if (comp == 0) {
            return median; // median буцааж байгаа боловч харьцуулалт буруу хийгдсэн
        } else if (comp < 0) {
            return search(array, key, left, median - 1);
        } else {
            return search(array, key, median + 1, right);
        }
    }
}
