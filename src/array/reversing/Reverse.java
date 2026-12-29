package array.reversing;

import java.util.Arrays;

public class Reverse {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9};
        int start = 0;
        int end = arr.length - 1;
        System.out.println("Reversing this array: "+ Arrays.toString(arr));
        while (start<end){
            int temp = arr[start];
            arr[start]  = arr[end];
            arr[end]= temp;

            start++;
            end--;
        }
        System.out.println("after reversing this array this become : "+Arrays.toString(arr));
    }
}
