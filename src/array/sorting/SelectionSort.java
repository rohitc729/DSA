package array.sorting;

import java.util.Arrays;

public class SelectionSort {
    public static int[] sort(int[] arr) {

        for (int i = 0; i < arr.length; i++) {
            int minimumIndex = i;
            for (int j = i+1; j < arr.length; j++) {
                if (arr[minimumIndex] > arr[j]) {
                    minimumIndex = j;
                }
            }
            int temp =arr[i];
            arr[i]= arr[minimumIndex];
            arr[minimumIndex] = temp;
        }

        return arr;
    }

    public static void main(String[] args) {
        int[] arr = { 3, 2, 5, 6, 7, 4, 3, 9 };
        System.out.println("Array befour sorted: " + Arrays.toString(arr));
        arr = sort(arr);
        System.out.println("Array after sorted: " + Arrays.toString(arr));
    }
}
