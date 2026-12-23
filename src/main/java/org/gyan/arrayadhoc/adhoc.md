Majority element is an element in an array whose frequency more than or equal to N/2
where N is the total number of elements in the array. This means if there are N elements,
we need to find the element that occurs at least N/2 times.

Approach                    Time Complexity         Space Complexity
1. Naive technique                 O(N2)                   O(1)

2. Sorting the array               O(N logN)               O(1)

3. Using a Hash Table              O(N)                    O(N)

4. Using Binary Search Tree        O(N logN)               O(N)

5. Boyer Moore Algorithm           O(N)                    O(1)
