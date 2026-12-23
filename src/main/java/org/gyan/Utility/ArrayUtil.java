package org.gyan.Utility;

public class ArrayUtil {
    public static void swap(int[] arr,int i,int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void printArray(int[] arr){
        System.out.print("Elements: ");
        for (int num:arr){
            System.out.print("\t"+num);
        }
        System.out.println();
    }
}
