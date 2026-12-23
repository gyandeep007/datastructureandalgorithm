package org.gyan.array.arraypartition;


import org.gyan.Utility.ArrayUtil;
import org.gyan.arraypartition.Problem;
import org.junit.jupiter.api.Test;

class ProblemTest {

    @Test
    void solve1V1() {
        int[] arr = {1,2,3,4,5,6,7,8,9,10};



    }

    @Test
    void solve1V2() {
        int[] arr = {1,2,3,4,5,6,7,8,9,10};

    }

    @Test
    void solve2V1() {
        int[] arr = {2,-9,10,12,5,-2,10,-4};
        ArrayUtil.printArray(arr);
        Problem.solve2V1(arr);
        ArrayUtil.printArray(arr);
    }

    @Test
    void solve3() {
        int[] arr = {2,0,2,1,1,0};
        ArrayUtil.printArray(arr);
        Problem.solve3(arr);
        ArrayUtil.printArray(arr);
    }
}