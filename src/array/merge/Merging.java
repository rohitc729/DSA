package array.merge;

import java.util.Arrays;

public class Merging {
    public static int[] merge(int[] arr1, int[] arr2) {
        int n = arr1.length;
        int m = arr2.length;

        int[] result = new int[n + m];

        for (int i = 0; i < n; i++) {
            result[i] = arr1[i];
        }
        for (int j = 0; j < m; j++) {
            result[n + j] = arr2[j];
        }
        return result;
    }
    public static int[] merge2(int[] arr1 , int[] arr2){
        int n =arr1.length;
        int m = arr2.length;

        int[] result = new int[n+m];

        int i=0;
        int j=0;
        int k=0;

        while(i<n && j<m){
            if(arr1[i] < arr2[j]){
                result[k] = arr1[i];
                i++;
            }else{
                result[k] = arr2[j];
                j++;
            }
            k++;
        }
        while(i<n){
            result[k] = arr1[i];
            i++;
            k++;
        }
        while(j<m){
            result[k] = arr2[j];
            j++;
            k++;
        }
        return result;
    }

    public static void main(String[] args) {

        int[] arr1 = { 1, 3, 5 };
        int[] arr2 = { 2, 4, 6, 7 };

        int[] result = merge(arr1, arr2);
        int[] result2 = merge2(arr1, arr2);
        System.out.println("------- merging to unsorted array --------------");
        System.out.println(Arrays.toString(arr1) + " + " + Arrays.toString(arr2) + " = " + Arrays.toString(result));
        System.out.println("------- merging to sorted array --------------");
        System.out.println(Arrays.toString(arr1) + " + " + Arrays.toString(arr2) + " = " + Arrays.toString(result2));

    }
}
