package org.gyan.arraypartition;

public class ThreeWayPartition {
    public static void solve1(int[] arr,int low, int high){
        int left=-1;
        int right= arr.length;
        int j=0;
        while (j<right){
            if(arr[j]<low){
                left++;
                ArrayUtil.swap(arr,left,j);
                j++;
            }else if(arr[j]>high){
                right--;
                ArrayUtil.swap(arr,j,right);
            }else{
                j++;
            }
        }
    }
}
