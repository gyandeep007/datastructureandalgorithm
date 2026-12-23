package org.gyan.arraypartition;


public class ArrayPartition {

    public static int  hoarePartition(int[] arr,int left,int right){

        int pivot = arr[0];
        while (true){
            while (arr[left]<pivot){
                left++;
            }
            while (arr[right]>pivot){
                right--;
            }
            if(left>=right){
                return right;
            }
            ArrayUtil.swap(arr,left,right);
            left++;
            right--;
        }
    }

    public static int lomutoPartition(int[] arr,int left,int right){
        int pivotIndex = right;
        int i = left-1;
        for (int j = 0;j<right;j++){
            if(arr[j] <= arr[pivotIndex]){
                i++;
                ArrayUtil.swap(arr,i,j);
            }
        }
        i++;
        ArrayUtil.swap(arr,i,pivotIndex);
        return i;
    }
}
