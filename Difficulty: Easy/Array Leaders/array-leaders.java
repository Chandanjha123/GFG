class Solution {
    static ArrayList<Integer> leaders(int arr[]) {
        // code here
        if (arr.length == 1) return new ArrayList<>(List.of(arr[0]));
           int rightMost = arr.length - 1;
           int leftMost = arr.length - 2;
           ArrayList<Integer> list = new ArrayList<>();
           list.add(arr[rightMost]);
           while (leftMost >= 0 && leftMost != rightMost) {
             if (arr[leftMost] >= arr[rightMost]) {
               rightMost--;
               if (leftMost == rightMost) {
                 list.add(arr[leftMost]);
                 leftMost--;
               }
             } else {
               leftMost--;
             }
           }
           Collections.reverse(list);
           return list;
    }
}
