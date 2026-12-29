package array.sorting;

import java.util.Arrays;

public class BubbleSort {
    public static int[] sort(int[] arr){
        int n = arr.length;
        for(int i = 0; i<n-1; i++){
            for(int j=0; j<n-1-i; j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        return arr;
    }
    public static void main(String[] args) {
        int[] arr = {3,2,5,6,7,4,3,9};
        System.out.println("After befour sorted: "+Arrays.toString(arr));
        arr= sort(arr);
        System.out.println("Array after sorted: "+Arrays.toString(arr));
    }
}
