# Partition an Array
>Partition is the problem where we are given
an element (known as pivot) and we have to
reorder elements of the array such that in the
modified array:
1. Pivot is in the correct index as per
sorting order
2. All elements before pivot should be
less than pivot but not necessarily in
sorted order.
3. All elements after pivot should be
larger than pivot but not necessarily in
sorted order.
---
For example:
Input array: [2, 9, 15, 1, 16, 4, 99]

Pivot element is 9

So, the partitioned array will be: [2, 1, 4, 9,
15, 16, 99]
---
# Three Way Partitioning technique
In this problem, an array is given along with a range consisting of two values, a low value
(l) and a high value (h). The objective is to sort the given array in such a manner that three partitions can be obtained consisting of
the following:
- Values less than l.
- Values between l and h.
- Values greater than h.
---
Note that in this problem, the elements in each partition need not be sorted, they can
appear in any order. Also note that the values l and h need not be present in the array.
---
Input arr = {6, 9, 11, 3, 8, 5, 19, 21}, l = 7 , h = 12

Output : {3, 5, 6, 8, 9, 11, 19, 21}