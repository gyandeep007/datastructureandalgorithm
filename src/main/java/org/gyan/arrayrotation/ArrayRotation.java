package org.gyan.arrayrotation;

public class ArrayRotation {
    //bruteforce
    //left rotate by k times
    // time complexity O(n*K)
    private static void leftRotate(int[] arr){
        int n = arr.length;
        int temp = arr[0];
        for (int i=1;i<n;i++){
            arr[i-1] = arr[i];
        }
        arr[n-1] = temp;
    }

    public static void leftRotate(int[] arr,int k){
        for (int i=1;i<=k;i++){
            leftRotate(arr);
        }
    }

    private static void rightRotate(int[] arr){
        int n = arr.length;
        int temp = arr[n-1];
        for (int i=n-1;i>0;i--){
            arr[i] = arr[i-1];
        }
        arr[0] = temp;
    }

    public static void rightRotate(int[] arr,int k){
        for (int i=1;i<=k;i++){
            rightRotate(arr);
        }
    }

    //reversal algorithm
    public static void solve(int[] arr,int d){
        reverse(arr,0,d-1);
        reverse(arr,d,arr.length-1);
        reverse(arr,0, arr.length-1);
    }

    private static void reverse(int[] arr,int start,int end){
        while (start<end){
            ArrayUtil.swap(arr,start,end);
            start++;
            end--;
        }
    }

}
