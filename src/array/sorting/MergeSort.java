package array.sorting;

import java.util.Arrays;

public class MergeSort {
    public static void  sort(int[] arr , int left , int right){
        if(left>=right){
            return ;
        }
        // find middle
        int mid = left + (right - left) /2;

        //divide left half
        sort(arr,left,mid);

        // divide right half
        sort(arr, mid+1, right);

        // merge both halves
        merge(arr,left,mid,right);
    }
    public static void merge(int[] arr,int left, int mid, int right){
        int n1 = mid - left +1;
        int n2 = right - mid;

        //create temporary array    
        int[] leftArr = new int[n1];
        int[] rightArr = new int[n2];

        // Copy elements into temporary arrays
        for (int i = 0; i < n1; i++) {
            leftArr[i] = arr[left + i];
        }

        for (int j = 0; j < n2; j++) {
            rightArr[j] = arr[mid + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = left;

         // Compare and merge
        while (i < n1 && j < n2) {

            if (leftArr[i] <= rightArr[j]) {
                arr[k] = leftArr[i];
                i++;
            } else {
                arr[k] = rightArr[j];
                j++;
            }

            k++;
        }
         // Copy remaining elements from left array
        while (i < n1) {
            arr[k] = leftArr[i];
            i++;
            k++;
        }

        // Copy remaining elements from right array
        while (j < n2) {
            arr[k] = rightArr[j];
            j++;
            k++;
        }

    }
    public static void main(String[] args) {
        int[] arr = { 4, 2, 5, 8, 5, 4, 32, 2, 4, 7 };
        System.out.println("Array befour sorted: " + Arrays.toString(arr));
        sort(arr,0,arr.length-1);
        System.out.println("Array after sorted: "+Arrays.toString(arr));
    }
}