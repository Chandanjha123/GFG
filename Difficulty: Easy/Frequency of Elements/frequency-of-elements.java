class Solution {
    public ArrayList<ArrayList<Integer>> countFreq(int[] arr) {
        // code here
        HashMap<Integer, Integer> freq = new LinkedHashMap<>();

           for (int num : arr) {
             if (freq.containsKey(num)) {
               freq.put(num,freq.get(num)+1);
             } else {
               freq.put(num, 1);
             }
           }
           ArrayList<ArrayList<Integer>> result = new ArrayList<>();
           if (freq.isEmpty()) {
             return result;
           }
           for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
             ArrayList<Integer> list = new ArrayList<>();
             int key = entry.getKey();
             int value = entry.getValue();
             list.add(key);
             list.add(value);
             result.add(list);
           }
           return result;
    }
}