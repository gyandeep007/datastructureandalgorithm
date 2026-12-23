package org.gyan.rollinghash;

import java.util.Map;

public class Algorithm {
    //generate hash for each substring of length 3 of given string
    public static void solve1(String str,int k){
        int base=5;
        int i=0;
        int j=0;
        int hash=0;
        int power = k-1;
        k--;
        while(j<str.length()){
            int current = (int)str.charAt(j)*(int)Math.pow(base,k);
            hash+=current;
            if(k>0){
                k--;
            }
            if (j-i+1 == 3) {
                System.out.println("substring :"+str.substring(i,j+1)+" hash value :"+hash);
                hash-=(int)str.charAt(i)*Math.pow(base,power);
                hash*= base;
                i++;

            }
            j++;
        }
    }

    private static int computeHash(String str){
       int n=str.length();
       int p = 5;
       int hash = 0;
       for (int i=0;i<n;i++){
           hash+=str.charAt(i)*(int)Math.pow(p,n-i-1);
       }
       return hash;
    }

    private static long rollingHash(String prev,char next){
        int base=5;
        int hash = computeHash(prev);
        int Hnext = (hash-prev.charAt(0)*(int)Math.pow(base,prev.length()-1))*base+next;
        return Hnext;
    }

}
