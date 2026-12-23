package org.gyan.arrayrotation;


import org.junit.jupiter.api.Test;

class ArrayRotationTest {

    @Test
    void leftRotate() {
        int[] arr = {1,2,3,4,5};
        ArrayRotation.leftRotate(arr,3);

    }

    @Test
    void rightRotate() {
        int[] arr = {1,2,3,4,5};

        ArrayRotation.rightRotate(arr,3);

    }

    @Test
    void solve() {
        int[] arr = {1,2,3,4,5};

        ArrayRotation.solve(arr,3);

    }
}