package array.sorting;

import java.util.Arrays;

public class InsertionSort {
    public static int[] sort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
        return arr;
    }

    public static void main(String[] args) {
        int arr[] = {  4,2, 3, 8, 9, 5, 3, 1 };
        System.out.println("Array befour sorted: " + Arrays.toString(arr));
        arr = sort(arr);
        System.out.println("Array after sorted: " + Arrays.toString(arr));
    }
}
