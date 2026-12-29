package array.updation;

import java.util.Arrays;
import java.util.Scanner;

public class Update {
    public static void display(int[] arr){
        System.out.println("New array is : "+Arrays.toString(arr));
    }
    public static void updateFirst(int[] arr){
        System.out.println("Enter the value");
        Scanner sc = new Scanner(System.in);
        int value = sc.nextInt();
        arr[0] = value;
        display(arr);
    }
    public static void updateLast(int[] arr){
        System.out.println("Enter the value");
        Scanner sc = new Scanner(System.in);
        int value = sc.nextInt();
        arr[arr.length-1]= value;
        display(arr);
    }
    public static void updateAtIndex(int[] arr){
        System.out.println("Enter 1. Index 2.value");
        Scanner sc = new Scanner(System.in);
        int index = sc.nextInt();
        int value = sc.nextInt();
        arr[index]=value;
        display(arr);
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9};
        System.out.println("the array elements: "+Arrays.toString(arr));
        int choice;
        while (true) {
           System.out.println("----------MENU----------");
           System.out.println("1.for first element update");
           System.out.println("2.for last element update");
           System.out.println("3.for index based updation");

           Scanner sc = new Scanner(System.in);
           choice= sc.nextInt();

           switch (choice) {
               case 1:updateFirst(arr); break;
               case 2:updateLast(arr); break;
               case 3:updateAtIndex(arr); break;
               default:System.out.println("Wrong choice"); return;
           }
        
        }
    }
}
