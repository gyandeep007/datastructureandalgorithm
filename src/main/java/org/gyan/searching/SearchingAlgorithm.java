package org.gyan.searching;

public class SearchingAlgorithm {

    //binary search
    //1. Iterative way
    public static int solve1(int[] arr,int start,int end,int key){
        while (start<=end){
            int mid = start + (end-start)/2;
            if(key == arr[mid]){
                return mid;
            }else if(key < arr[mid]){
                end=mid-1;
            }else{
                start = mid+1;
            }
        }
        return -1;
    }

    //recursive way
    public static int solve2(int[] arr,int start,int end,int key){
        if(start>end){
            return -1;
        }
        int mid = start+(end-start)/2;
        if(key == arr[mid])
            return mid;
        else if (key < arr[mid]) {
            return solve2(arr,start,mid-1,key);
        }else
            return solve2(arr,mid+1,end,key);
    }
}
