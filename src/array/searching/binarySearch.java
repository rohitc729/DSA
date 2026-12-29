package array.searching;

import java.util.Scanner;

public class binarySearch {
    public static int binarySearch(int[] arr, int key) {
        int first = 0;
        int last = arr.length - 1;

        while (first <= last) {
            int mid = first + (last - first) / 2; // Mid ko loop ke andar update karna zaroori hai

            if (arr[mid] == key) {
                return mid;
            } else if (arr[mid] > key) {
                last = mid - 1;
            } else {
                first = mid + 1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7};
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the key:");
        int key = sc.nextInt();
        int result = binarySearch(arr,key);
        if(result==-1){
            System.out.println("element not found");
        }else{
            System.out.println("Element found at :" + result +" Index");
        }
    }
}
