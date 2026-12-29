package array.copyarray;

import java.util.Arrays;

public class CopyArray {

    public static void main(String[] args) {
        int[] original = {10, 20, 30, 40, 50};

        System.out.println("Original Array: " + Arrays.toString(original));
        System.out.println("----------------------------------------");

        // 1. Loop ki madad se copy karna
        int[] copyUsingLoop = new int[original.length];
        for (int i = 0; i < original.length; i++) {
            copyUsingLoop[i] = original[i];
        }
        System.out.println("1. Copy using Loop: " + Arrays.toString(copyUsingLoop));

        // 2. Arrays.copyOf() se copy karna
        int[] copyUsingArraysCopyOf = Arrays.copyOf(original, original.length);
        System.out.println("2. Copy using Arrays.copyOf(): " + Arrays.toString(copyUsingArraysCopyOf));

        // 3. System.arraycopy() se copy karna
        int[] copyUsingSystemArrayCopy = new int[original.length];
        System.arraycopy(original, 0, copyUsingSystemArrayCopy, 0, original.length);
        System.out.println("3. Copy using System.arraycopy(): " + Arrays.toString(copyUsingSystemArrayCopy));

        System.out.println("----------------------------------------");
        System.out.println("--- Difference / Independence Demonstration ---");

        // Copied array me badlaav (change) karke dekhte hain
        copyUsingLoop[0] = 99;

        System.out.println("After changing copyUsingLoop[0] = 99:");
        System.out.println("Original Array[0]: " + original[0] + " (Unchanged)");
        System.out.println("Copied Array[0]  : " + copyUsingLoop[0] + " (Changed)");
    }
}
