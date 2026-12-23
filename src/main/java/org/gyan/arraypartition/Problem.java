package org.gyan.arraypartition;

public class Problem {
    // problem based on movement of array element

    //move even number to front of array
    //1. order of element not required (Hoare's partition)
    public static int solve1V1(int[] arr){
        int left = 0;
        int right = arr.length-1;
        while (true){
            while (arr[left]%2 == 0){
                left++;
            }
            while (arr[right] % 2 !=0){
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

    //2. order of element  required (Hoare's partition)
    public static int solve1V2(int[] arr){
        int i=-1;
        for (int j=0;j< arr.length;j++){
            if(arr[j]%2 ==0){
                i++;
                ArrayUtil.swap(arr,i,j);
            }
        }
        return i+1;
    }
    //move negative elements to front of array
    public static void solve2V1(int[] arr){
        int left = 0;
        int right = arr.length-1;
        while (true){
            while (arr[left] <0){
                left++;
            }
            while (arr[right]>0){
                right--;
            }
            if(left>= right){
                return;
            }
            ArrayUtil.swap(arr,left,right);
            left++;
            right--;
        }
    }

    //We have three colors of stone red, white, and
    //blue, we need to arrange these stones in one
    //order such that every same color of stones
    //forms one group
    //red=0,white=1,blue=2
    public static void solve3(int[] arr){
        int left=-1;
        int right=arr.length;
        int j=0;
        while (j<right){
            if(arr[j] == 0){
                left++;
                ArrayUtil.swap(arr,left,j);
                j++;
            } else if (arr[j] == 2) {
                right--;
                ArrayUtil.swap(arr,j,right);

            }else {
                j++;
            }
        }
    }
}
