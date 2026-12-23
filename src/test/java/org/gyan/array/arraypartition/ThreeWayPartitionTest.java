package org.gyan.array.arraypartition;

import org.gyan.arraypartition.ThreeWayPartition;
import org.junit.jupiter.api.Test;

class ThreeWayPartitionTest {

    @Test
    void solve1() {
        int[] arr = {6,9,11,3,8,5,19,21};
        ArrayUtil.printArray(arr);
         ThreeWayPartition.solve1(arr,7,12);

        ArrayUtil.printArray(arr);
    }
}