package array.deletion;

import java.util.Arrays;
import java.util.Scanner;

public class Deletion {
    public static int deleteFirst(int[] arr, int size) {
        if (size == 0) {
            System.out.println("array is empty");
            return size;
        }
        for (int i = 0; i < size-1; i++) {
            arr[i] = arr[i + 1];
        }
        arr[size - 1] = 0;
        return size-1;
    }

    public static int deleteEnd(int[] arr, int size) {
        if (0 == size) {
            System.out.println("Array is empty");
            return size;
        }
        arr[size - 1] = 0;
        return size-1;
    }

    public static int deleteAtPos(int[] arr,int size) {
        System.out.println("Enter the index value: ");
        Scanner sc = new Scanner(System.in);
        int index = sc.nextInt();

        if(index<0 || size<=index){
            System.out.println("wrong index");
            return size;
        }
        for (int i =index; i<size-1; i++){
            arr[i] = arr[i+1];
        }
        arr[size-1] = 0;
        return size;
    }
    public static void display(int[] arr){
        System.out.println("The remaining element is :" + Arrays.toString(arr));
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        System.out.println("Array elements is : " + Arrays.toString(arr));

        int choice;
        int size = 9;

        while (true) {
            System.out.println("1. for delete At start");
            System.out.println("2. for delete At End");
            System.out.println("3. for delete At Given pos");
            Scanner sc = new Scanner(System.in);
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    size = deleteFirst(arr, size);
                    display(arr);
                    break;
                case 2:
                    size = deleteEnd(arr, size);
                    display(arr);
                    break;
                case 3:
                    size = deleteAtPos(arr,size);
                    display(arr);
                    break;
                default:
                    System.out.println("Wrong choice");
                    return;
            }
        }
    }
}
