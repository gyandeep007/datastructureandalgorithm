package org.gyan.arrayadhoc;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProblemTest {

    @Test
    void solve1V1() {
     int[] arr = {1,2,2,2,2,3,5};
        System.out.println(Problem.solve1V1(arr));
    }

    @Test
    void solve1V3() {
        int[] arr = {1};
        System.out.println(  Problem.solve1V3(arr));

    }

    @Test
    void solve1V4() {
        int[] arr = {8,8,7,7,7};
        System.out.println(  Problem.solve1V4(arr));
    }
}