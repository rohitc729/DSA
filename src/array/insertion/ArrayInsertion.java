package array.insertion;

import java.util.Scanner;

public class ArrayInsertion {

    // Method to insert element at the beginning (index 0)
    public static int insertAtFirst(int[] arr, int size) {
         if(size >= arr.length){
            System.out.println("Array is full");
            return size;
        }
        System.out.println("Enter the element : ");
        Scanner sc = new Scanner(System.in);
        int value = sc.nextInt();

        for(int i=size-1; i>=0; i--){
            arr[i+1] = arr[i];
        }
        arr[0]= value; 
        return size+1 ;
    }

    // Method to insert element at the end (index size)
    public static int insertAtEnd(int[] arr, int size) {
        if (size >= arr.length) {
            System.out.println("Array is full! Cannot insert.");
            return size;
        }

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the element to insert at end:");
        int num = sc.nextInt();

        arr[size] = num;
        size++;
        System.out.println("Element inserted successfully.");
        return size;
    }

    // Method to insert element at a specific index
    public static int insertAtIndex(int[] arr, int size) {
       if(size>= arr.length){
        System.out.println("Array is full ! cannot insert");
        return size;
       }
       
        return size;
    }

    // Method to display elements of the array
    public static void displayElements(int[] arr, int size) {
        if (size == 0) {
            System.out.println("Array is empty.");
        } else {
            System.out.println("Array elements:");
            for (int i = 0; i < size; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the capacity of array:");
        int capacity = sc.nextInt();

        int[] arr = new int[capacity];
        int size = 0; // Current number of elements in array
        int choice;

        while (true) {
            System.out.println("\n--- Menu ---");
            System.out.println("Enter '1' to insert element at first");
            System.out.println("Enter '2' to insert element at end");
            System.out.println("Enter '3' to insert element at given index");
            System.out.println("Enter '4' to display all array elements");
            System.out.println("Enter '5' to exit the program");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    size = insertAtFirst(arr, size);
                    break;
                case 2:
                    size = insertAtEnd(arr, size);
                    break;
                case 3:
                    size = insertAtIndex(arr, size);
                    break;
                case 4:
                    displayElements(arr, size);
                    break;
                case 5:
                    System.out.println("Exiting program...");
                    return;
                default:
                    System.out.println("Wrong choice! Please enter a valid option.");
                    break;
            }
        }
    }
}
