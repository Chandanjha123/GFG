class Solution {
  public int firstNonRepeating(int[] arr) {
    HashMap<Integer, Integer> appearsOnce = new LinkedHashMap<>();
    int ans = 0;
    for (int num : arr) {
      appearsOnce.put(num, appearsOnce.getOrDefault(num, 0) + 1);
    }
    for (Map.Entry<Integer, Integer> entry : appearsOnce.entrySet()) {
      int key = entry.getKey();
      int value = entry.getValue();
      if (value == 1) {
        ans = key;
        break;
      }
    }
    return ans;
  }
}
