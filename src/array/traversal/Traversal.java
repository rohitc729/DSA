package array.traversal;

public class Traversal {
    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50};
        System.out.println("----------this is order traversal----------");
        for(int i = 0; i< arr.length; i++){
            System.out.println("The element: "+ arr[i] + " at index: "+i);
        }
        System.out.println("----------this is revers order travarsal----------");
        for (int i = arr.length-1; i>=0; i--){
            System.out.println("The element: "+ arr[i] + " at index: "+i);
        }
    }
}
