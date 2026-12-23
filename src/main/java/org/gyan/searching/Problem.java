package org.gyan.searching;

public class Problem {
    //peak element: The peak element in an array is an array
    //element which is not smaller than its
    //neighbors

    public static int solve1(int[] arr,int start,int end){
        if(start==end)
            return arr[start];
        if(start+1==end){
            return arr[start]>arr[end]?start:end;
        }
        int mid = start+(end-start)/2;
        if(arr[mid]>arr[mid-1] && arr[mid]>arr[mid+1])
            return mid;
        else if(arr[mid]<arr[mid-1] )
            return solve1(arr,start,mid-1);
        else
            return solve1(arr,mid+1,end);
    }
}
