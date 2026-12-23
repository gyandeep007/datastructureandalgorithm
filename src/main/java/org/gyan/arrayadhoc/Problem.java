package org.gyan.arrayadhoc;

import java.util.*;

public class Problem {
    //majority problem
    //1. brute force
    public static int solve1V1(int[] arr){
        int n = arr.length;
        int requiredCount = n/2;
        int majorityCount=0;
        int majorityElement=-1;
        for (int i=0;i<n;i++){
            int currentCount=0;
            for (int j=0;j<n;j++){
                if(arr[i] == arr[j]){
                    currentCount++;
                }
            }
            if(currentCount>=requiredCount && currentCount> majorityCount){
                majorityCount  = currentCount;
                majorityElement = arr[i];
            }
        }
        return majorityElement;
    }
    //2. solve by sorting array NlogN
    public static int solve1V2(int[] arr){
        Arrays.sort(arr);
        int n=arr.length;
        int requiredCount=n/2;
        int majorityElement=-1;
        int majorityCount=0;
        int count=1;
        for (int i=0;i<n;i++){
            if(arr[i-1] == arr[i]){
                count++;
            }else{
                if(count>=requiredCount && count>majorityCount){
                    majorityElement = arr[i-1];
                    majorityCount = count;
                }
                count=1;
            }
        }
        if(count>=requiredCount && count > majorityCount){
            majorityElement = arr[n-1];
            majorityCount = count;
        }
        return majorityElement;
    }
    //3. using haspmap
    public static int solve1V3(int[] arr){
        Map<Integer,Integer> map = new TreeMap<>(Collections.reverseOrder());
        int n= arr.length;
        int majorityCount=0;
        int majorityElement=-1;
        for (int num:arr){
           if(map.containsKey(num)){
               map.put(num,map.get(num)+1);
               if(map.get(num)>=n/2 && map.get(num)>majorityCount){
                   majorityElement=num;
                   majorityCount = map.get(num);
               }
           }else {
               map.put(num,1);
           }

        }
       return majorityElement!=-1?majorityElement:arr[0];
    }
    //4.boyer moore algorithm
    public static int solve1V4(int[] arr){
        int count=0;
        int n=arr.length;
        int majorityElement=-1;
        for (int i=0;i<n;i++){
            if(count==0){
                majorityElement=arr[i];
                count=1;
            }else if(arr[i] == majorityElement){
                count++;
            }else {
                count--;
            }
        }
        return isMajorityElement(arr,majorityElement)?majorityElement:-1;
    }
    private static boolean isMajorityElement(int[] arr,int key){
        int count=0;
        for (int num:arr){
            if(num==key){
                count++;
            }
        }
        return count>=arr.length/2;
    }
}
