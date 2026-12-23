package org.gyan.array;

import org.gyan.Utility.ArrayUtil;
import org.gyan.arraypartition.ArrayPartition;
import org.junit.jupiter.api.Test;

class ArrayPartitionTest {

    @Test
    void hoarePartition() {
        int[] arr = {5,3,8,4,2,7,1,10};
        ArrayUtil.printArray(arr);
       int j= ArrayPartition.hoarePartition(arr,0,arr.length-1);
        System.out.println(j);
        ArrayUtil.printArray(arr);
    }
}