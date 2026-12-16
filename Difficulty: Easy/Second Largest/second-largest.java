class Solution {
    public int getSecondLargest(int[] arr) {
        // code here
        Set<Integer> set = new HashSet<>();

           for (int num : arr) {
             set.add(num);
           }
           if (set.size() <= 1) return -1;

           int largest = Integer.MIN_VALUE;
           int secondLargest = Integer.MIN_VALUE;

           for (int val : set) {
             if (val > largest) {
               secondLargest = largest;
               largest = val;
             } else if (val > secondLargest) {
               secondLargest = val;
             }
           }
           return secondLargest;
    }
}